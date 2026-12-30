package com.project.itam.rental;

import com.project.itam.common.BusinessException;
import com.project.itam.common.CommonErrorCode;
import com.project.itam.equipment.EquipmentMapper;
import com.project.itam.equipment.dto.EquipmentResponse;
import com.project.itam.rental.dto.RentalCreateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RentalService {

    private final RentalMapper rentalMapper;
    private final EquipmentMapper equipmentMapper;

    // 전체 대여 목록
    public List<Rental> getRentals(){
        List<Rental> rentals = rentalMapper.getRentals();
        for(Rental rental : rentals){
            rental.setEquipments(rentalMapper.getRentalEquipments(rental.getRentalRequestId()));
        }
        return rentals;
    }

    // 내 대여 목록
    public List<Rental> getMyRentals(Long userId){
        List<Rental> rentals = rentalMapper.getMyRentals(userId);
        for(Rental rental : rentals){
            rental.setEquipments(rentalMapper.getRentalEquipments(rental.getRentalRequestId()));
        }
        return rentals;
    }

    // 대여 신청
    @Transactional
    public void createRental(RentalCreateRequest request, Long userId){
        LocalDate startDt = request.getStartDt();
        LocalDate endDt = request.getEndDt();
        LocalDate today = LocalDate.now();
        LocalDate maxEndDt = startDt.plusDays(13); // 시작일 포함 14일

        // 날짜 확인
        if(startDt.isBefore(today) || endDt.isBefore(startDt) || endDt.isAfter(maxEndDt)){
            throw new BusinessException(CommonErrorCode.INVALID_RENTAL_PERIOD);
        }

        // 신청서 저장
        Rental rental = new Rental();
        rental.setUserId(userId);
        rental.setStartDt(startDt);
        rental.setEndDt(endDt);
        rentalMapper.createRental(rental);
        rentalMapper.createStatusHistory(rental.getRentalRequestId(), null, "REQUESTED", userId);

        // 장비 저장
        for(Long equipmentId : request.getEquipmentIds()){
            EquipmentResponse equipment = equipmentMapper.getEquipment(equipmentId);
            if(equipment == null || equipment.getStatusCd().equals("REPAIR")){
                throw new BusinessException(CommonErrorCode.RENTAL_UNAVAILABLE);
            }
            // 기간이 겹치면 안 됨
            if(rentalMapper.countOverlap(equipmentId, startDt, endDt) > 0){
                throw new BusinessException(CommonErrorCode.RENTAL_UNAVAILABLE);
            }
            rentalMapper.createRentalDetail(rental.getRentalRequestId(), equipmentId);
        }
    }

    // 신청 취소
    @Transactional
    public void cancelRental(Long rentalRequestId, Long userId){
        if(rentalMapper.cancelRental(rentalRequestId, userId) > 0){
            rentalMapper.createStatusHistory(rentalRequestId, "REQUESTED", "CANCELED", userId);
        }
    }

    // 대여 반려
    @Transactional
    public void rejectRental(Long rentalRequestId, String rejectRsn, Long procUserId){
        if(rentalMapper.rejectRental(rentalRequestId, rejectRsn, procUserId) > 0){
            rentalMapper.createStatusHistory(rentalRequestId, "REQUESTED", "REJECTED", procUserId);
        }
    }

    // 대여 승인
    @Transactional
    public void approveRental(Long rentalRequestId, Long procUserId){
        // 신청서를 대여 중으로 (0이면 이미 처리된 신청)
        if(rentalMapper.approveRental(rentalRequestId, procUserId) == 0){
            throw new BusinessException(CommonErrorCode.RENTAL_ALREADY_PROCESSED);
        }
        rentalMapper.createStatusHistory(rentalRequestId, "REQUESTED", "RENTED", procUserId);

        // 장비도 대여 중으로 (0이면 빌릴 수 없는 장비)
        List<EquipmentResponse> equipments = rentalMapper.getRentalEquipments(rentalRequestId);
        for(EquipmentResponse equipment : equipments){
            if(rentalMapper.rentEquipment(equipment.getEquipmentId()) == 0){
                throw new BusinessException(CommonErrorCode.RENTAL_UNAVAILABLE);
            }
        }
    }
}

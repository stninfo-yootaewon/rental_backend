package com.project.itam.rental;

import com.project.itam.equipment.dto.EquipmentResponse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface RentalMapper {
    List<Rental> getRentals();

    List<Rental> getMyRentals(@Param("userId") Long userId);

    List<EquipmentResponse> getRentalEquipments(@Param("rentalRequestId") Long rentalRequestId);

    int countOverlap(@Param("equipmentId") Long equipmentId, @Param("startDt") LocalDate startDt, @Param("endDt") LocalDate endDt);

    void createRental(Rental rental);

    void createRentalDetail(@Param("rentalRequestId") Long rentalRequestId, @Param("equipmentId") Long equipmentId);

    int cancelRental(@Param("rentalRequestId") Long rentalRequestId, @Param("userId") Long userId);

    int approveRental(@Param("rentalRequestId") Long rentalRequestId, @Param("procUserId") Long procUserId);

    int rejectRental(@Param("rentalRequestId") Long rentalRequestId, @Param("rejectRsn") String rejectRsn, @Param("procUserId") Long procUserId);

    int rentEquipment(@Param("equipmentId") Long equipmentId);

    void createStatusHistory(@Param("rentalRequestId") Long rentalRequestId, @Param("beforeStatusCd") String beforeStatusCd, @Param("afterStatusCd") String afterStatusCd, @Param("procUserId") Long procUserId);
}

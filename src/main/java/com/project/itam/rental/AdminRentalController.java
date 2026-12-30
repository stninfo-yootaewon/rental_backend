package com.project.itam.rental;

import com.project.itam.common.ApiResponse;
import com.project.itam.rental.dto.RentalRejectRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

// 관리자 전용 대여 승인 관리 API
@RestController
@RequestMapping("/api/admin/rental")
@RequiredArgsConstructor
public class AdminRentalController {

    private final RentalService rentalService;

    // 대여 신청 목록 조회
    @GetMapping
    public ApiResponse getRentals(){
        return ApiResponse.ok(rentalService.getRentals());
    }

    // 대여 승인
    @PostMapping("/approve/{rentalRequestId}")
    public ApiResponse approveRental(@PathVariable Long rentalRequestId, @SessionAttribute("userId") Long procUserId){
        rentalService.approveRental(rentalRequestId, procUserId);
        return ApiResponse.ok("대여 승인 완료");
    }

    // 대여 반려
    @PostMapping("/reject/{rentalRequestId}")
    public ApiResponse rejectRental(@PathVariable Long rentalRequestId, @Valid @RequestBody RentalRejectRequest request, @SessionAttribute("userId") Long procUserId){
        rentalService.rejectRental(rentalRequestId, request.getRejectRsn(), procUserId);
        return ApiResponse.ok("대여 반려 완료");
    }
}

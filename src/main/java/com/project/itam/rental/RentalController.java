package com.project.itam.rental;

import com.project.itam.common.ApiResponse;
import com.project.itam.rental.dto.RentalCreateRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rental")
@RequiredArgsConstructor
public class RentalController {

    private final RentalService rentalService;

    // 내 대여 이력 조회
    @GetMapping("/my")
    public ApiResponse getMyRentals(@SessionAttribute("userId") Long userId){
        return ApiResponse.ok(rentalService.getMyRentals(userId));
    }

    // 대여 신청
    @PostMapping("/create")
    public ApiResponse createRental(@Valid @RequestBody RentalCreateRequest request, @SessionAttribute("userId") Long userId){
        rentalService.createRental(request, userId);
        return ApiResponse.ok("대여 신청 완료");
    }

    // 신청 취소
    @PostMapping("/cancel/{rentalRequestId}")
    public ApiResponse cancelRental(@PathVariable Long rentalRequestId, @SessionAttribute("userId") Long userId){
        rentalService.cancelRental(rentalRequestId, userId);
        return ApiResponse.ok("대여 신청 취소 완료");
    }
}

package com.parichakra.nepalienglishdateconverter.controller;

import com.parichakra.nepalienglishdateconverter.dto.AdDateRequest;
import com.parichakra.nepalienglishdateconverter.dto.ApiResponse;
import com.parichakra.nepalienglishdateconverter.dto.BsDateRequest;
import com.parichakra.nepalienglishdateconverter.dto.DateConversionResult;
import com.parichakra.nepalienglishdateconverter.service.DateConversionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/date")
public class DateConversionController {

    @Autowired
    private  DateConversionService dateConversionService;


    @PostMapping("/bs-to-ad")
    public ApiResponse<DateConversionResult> convertBsToAd(
            @RequestBody BsDateRequest request) {

        DateConversionResult result =
                dateConversionService.convertBsToAd(request.year(), request.month(), request.day());

        return new ApiResponse<>(
                true,
                "Conversion successful",
                result,
                LocalDateTime.now()
        );
    }

    @PostMapping("/ad-to-bs")
    public ApiResponse<DateConversionResult> convertAdToBs(
            @RequestBody AdDateRequest request) {

        DateConversionResult result =
                dateConversionService.convertAdToBs(request.year(), request.month(), request.day());

        return new ApiResponse<>(
                true,
                "Conversion successful",
                result,
                LocalDateTime.now()
        );
    }
}

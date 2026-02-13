package com.parichakra.nepalienglishdateconverter.service;

import com.parichakra.nepalienglishdateconverter.dto.DateConversionResult;
import com.parichakra.nepalienglishdateconverter.exception.DateNotFoundException;
import com.parichakra.nepalienglishdateconverter.model.DateMapping;
import com.parichakra.nepalienglishdateconverter.repository.NepaliDateRepository;
import org.springframework.stereotype.Service;

@Service
public class DateConversionService {
    private final NepaliDateRepository repository;

    public DateConversionService(NepaliDateRepository repository) {
        this.repository = repository;
    }

    public DateConversionResult convertBsToAd(int y, int m, int d) {

        DateMapping mapping = repository
                .findByBsDate(y, m, d)
                .orElseThrow(() ->
                        new DateNotFoundException("BS Date not found"));

        return new DateConversionResult(
                "BS",
                "AD",
                mapping.bsDate().year(),
                mapping.bsDate().month(),
                mapping.bsDate().day(),
                mapping.adDate().year(),
                mapping.adDate().month(),
                mapping.adDate().day(),
                mapping.formattedAdDate()
        );
    }

    public DateConversionResult convertAdToBs(int y, int m, int d) {

        DateMapping mapping = repository
                .findByAdDate(y, m, d)
                .orElseThrow(() ->
                        new DateNotFoundException("AD Date not found"));

        return new DateConversionResult(
                "AD",
                "BS",
                mapping.adDate().year(),
                mapping.adDate().month(),
                mapping.adDate().day(),
                mapping.bsDate().year(),
                mapping.bsDate().month(),
                mapping.bsDate().day(),
                null
        );
    }
}

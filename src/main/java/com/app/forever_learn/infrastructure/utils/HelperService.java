package com.app.forever_learn.infrastructure.utils;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Service;

@Service
public class HelperService {

    public String convertInstantToString(Instant date) {
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern(Constant.FORMAT_DATE_TIME)
                .withZone(ZoneId.systemDefault());
        return inputFormatter.format(date);
    }

    public String convertLocalDateTimeToString(LocalDateTime dateTime) {
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern(Constant.FORMAT_DATE_TIME);
        return dateTime.format(inputFormatter);
    }
}

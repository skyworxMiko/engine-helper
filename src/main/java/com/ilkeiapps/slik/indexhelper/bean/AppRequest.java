package com.ilkeiapps.slik.indexhelper.bean;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Setter
@Getter
@FieldNameConstants
public class AppRequest {

    private Integer staggingRequestId;
    private String refferenceId;
    private LocalDateTime insertTime;
    private Integer searchingMethod;
    private String debiturName;
    private String genderType;
    private LocalDate dateOfBirth;
    private String ktp;
    private String npwp;
    private String passportNumber;
    private Boolean idFormatException;
    private String requestPurpose;
    private String requestStatus;
    private LocalDateTime processingTime;
    private String errorRemarks;
}


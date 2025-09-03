// com.app.forever_learn.domain.exception.DomainErrorCode.java
package com.app.forever_learn.domain.exception;

import lombok.Getter;

@Getter
public enum DomainErrorCode {
    // Authentication
    USERNAME_ALREADY_EXISTS("DOMAIN_AUTH_001", "Username already exists"),
    EMAIL_ALREADY_EXISTS("DOMAIN_AUTH_002", "Email already exists"),
    PHONE_ALREADY_EXISTS("DOMAIN_AUTH_003", "Phone already exists"),

    // Seller
    SELLER_USERNAME_EXISTS("DOMAIN_SELLER_001", "Seller username already exists"),
    SELLER_EMAIL_EXISTS("DOMAIN_SELLER_002", "Seller email already exists"),
    SELLER_PHONE_EXISTS("DOMAIN_SELLER_003", "Seller phone already exists"),

    // Role
    ROLE_NAME_NOT_FOUND("DOMAIN_ROLE_001", "Role name not found"),

    // Other domain errors
    VALIDATION_ERROR("DOMAIN_VAL_001", "Validation failed"),
    BUSINESS_RULE_VIOLATION("DOMAIN_BIZ_001", "Business rule violation"),

    // Reverse Auction
    INVALID_OFFER_SUBMITTED_TIME("DOMAIN_REV_AUC_001", "Invalid offer submitted time"),
    OFFER_SUBMITTED_AFTER_REQUEST_END_TIME("DOMAIN_REV_AUC_002", "Offer submitted after request end time"),

    // Transaction
    INVALID_TRANSACTION_STATUS_TRANSITION("DOMAIN_TXN_001", "Invalid transaction status transition"),
    TRANSACTION_EXPIRY_TIME_NOT_REACHED("DOMAIN_TXN_002", "Transaction expiry time not reached"),

    // Shipment
    INVALID_SHIPMENT_STATUS_TRANSITION("DOMAIN_SHP_001", "Invalid shipment status transition"),
    ;

    private final String code;
    private final String defaultMessage;

    DomainErrorCode(String code, String defaultMessage) {
        this.code = code;
        this.defaultMessage = defaultMessage;
    }

}
package com.app.forever_learn.infrastructure.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {
    // Auth errors (1000-1999)
    INVALID_CREDENTIALS("AUTH-1001", HttpStatus.UNAUTHORIZED, "Invalid username or password"),
    UNAUTHORIZED("AUTH-1002", HttpStatus.UNAUTHORIZED, "Unauthorized access"),
    TOKEN_EXPIRED("AUTH-1003", HttpStatus.UNAUTHORIZED, "Authentication token has expired"),
    INVALID_TOKEN("AUTH-1004", HttpStatus.UNAUTHORIZED, "Invalid authentication token"),
    ACCESS_DENIED("AUTH-1005", HttpStatus.FORBIDDEN, "Access denied"),

    // User errors (2000-2999)
    USER_NOT_FOUND("USER-2001", "User not found"),
    USERNAME_ALREADY_EXISTS("USER-2002", "Username already exists"),
    EMAIL_ALREADY_EXISTS("USER-2003", "Email already exists"),
    INVALID_USER_DATA("USER-2004", "Invalid user data provided"),
    INVALID_PASSWORD("USER-2005", "Invalid current password"),

    // Validation errors (3000-3999)
    INVALID_REQUEST("VAL-3001", "Invalid request data"),
    MISSING_REQUIRED_FIELD("VAL-3002", "Required field is missing"),
    INVALID_FORMAT("VAL-3003", "Data format is invalid"),

    // Business logic errors (4000-4999)
    BUSINESS_RULE_VIOLATION("BIZ-4001", "Business rule violation"),
    OPERATION_NOT_ALLOWED("BIZ-4002", "Operation not allowed"),
    SELLER_NOT_FOUND("SELLER-2001", HttpStatus.BAD_REQUEST, "Seller not found"),
    REJECT_REASON_NOT_FOUND("SELLER-2002", HttpStatus.BAD_REQUEST, "Reject reason not found"),

    // Certification errors
    CERTIFICATION_TYPE_NOT_FOUND("CERTIFICATION_TYPE-2001", "Certification type not found"),
    CERTIFICATION_NOT_FOUND("CERTIFICATION-2001", "Certification not found"),
    CERTIFICATION_TYPE_ALREADY_EXISTS("CERTIFICATION_TYPE-2002", "Certification type already exists"),
    CERTIFICATION_NUMBER_ALREADY_EXISTS("CERTIFICATION_NUMBER-2001", "Certification number already exists"),
    EXPIRATION_DATE_BEFORE_ISSUE_DATE("CERTIFICATION-2002", "Expiration date is before issue date"),
    // Buyer errors
    BUYER_NOT_FOUND("BUYER-2001", HttpStatus.BAD_REQUEST, "Buyer not found"),

    // Document errors
    DOCUMENT_NAME_EXISTS("DOCUMENT-2001", "Document name already exists"),
    DOCUMENT_NOT_FOUND("DOCUMENT-2002", "Document not found"),

    // Bank errors
    BANK_ACCOUNT_EXISTS("BANK_ACCOUNT-2001", "Bank account already exists"),
    BANK_ACCOUNT_NOT_FOUND("BANK_ACCOUNT-2002", "Bank account not found"),

    // Category errors
    CATEGORY_NAME_EXISTS("CATEGORY-2001", "Category name already exists"),
    CATEGORY_NOT_FOUND("CATEGORY-2002", "Category not found"),

    // Product errors
    PRODUCT_NAME_EXISTS("PRODUCT-2001", "Product name already exists"),
    PRODUCT_NOT_FOUND("PRODUCT-2002", "Product not found"),

    // System errors (9000-9999)
    INTERNAL_ERROR("SYS-9001", "Internal server error"),
    SERVICE_UNAVAILABLE("SYS-9002", "Service unavailable"),
    DATABASE_ERROR("SYS-9003", "Database operation failed"),

    // Contact errors
    CONTACT_INFO_NOT_FOUND("CONTACT_INFO-2001", "Contact info not found"),

    // Listing errors
    LISTING_NOT_FOUND("LISTING-2001", "Listing not found"),
    LISTING_NOT_ACTIVE("LISTING-2002", "Listing is not open for bidding"),
    INVALID_LISTING_TYPE("LISTING-2003", "Invalid listing type"),
    INVALID_LISTING_STATUS("LISTING-2004", "Listing is not active"),
    LISTING_IMAGE_NOT_FOUND("LISTING_IMAGE-2001", "Listing image not found"),

    // Auction errors
    AUCTION_NOT_FOUND("AUCTION-2001", "Auction not found"),

    // Auction history errors
    INVALID_BID_PRICE("AUCTION_HISTORY-2001", "Bid price is not valid"),

    // Favorite errors
    ALREADY_FAVORITED("FAVORITE-2001", "Listing already added to favorites"),
    FAVORITE_NOT_FOUND("FAVORITE-2002", "Favorite listing not found"),

    // Reverse auction errors
    REVERSE_AUCTION_REQUEST_NOT_FOUND("REVERSE_AUCTION_REQUEST-2001", "Reverse auction request not found"),
    REVERSE_AUCTION_REQUEST_IMAGE_NOT_FOUND("REVERSE_AUCTION_REQUEST_IMAGE-2001",
            "Reverse auction request image not found"),
    REVERSE_AUCTION_REQUEST_NOT_ACTIVE("REVERSE_AUCTION_REQUEST-2002", "Reverse auction request is not active"),
    REVERSE_AUCTION_REQUEST_ALREADY_COMPLETED("REVERSE_AUCTION_REQUEST-2003",
            "Reverse auction request has already been completed"),
    REVERSE_AUCTION_REQUEST_NOT_COMPLETED("REVERSE_AUCTION_REQUEST-2003",
            "Reverse auction request has not been completed"),

    // Order errors
    ORDER_NOT_FOUND("ORDER-2001", "Order not found"),
    ORDER_ALREADY_EXISTS("ORDER-2002", "Order already exists for this listing and buyer"),
    INSUFFICIENT_QUANTITY("ORDER-2003", "Requested quantity exceeds available quantity"),
    INVALID_STATUS_TRANSITION("ORDER-2004", "Invalid order status transition"),

    // Seller offer errors
    SELLER_OFFER_NOT_FOUND("SELLER_OFFER-2001", "Seller offer not found"),
    SELLER_OFFER_ALREADY_EXISTS("SELLER_OFFER-2002", "Seller offer already exists for this request"),
    SELLER_OFFER_NOT_ACTIVE("SELLER_OFFER-2003", "Seller offer is not active"),
    SELLER_OFFER_ALREADY_PICKED("SELLER_OFFER-2004", "Seller offer has already been picked as winner"),

    // Transaction errors
    INVALID_TRANSACTION("TRANSACTION-2001", "Invalid transaction"),
    TRANSACTION_NOT_FOUND("TRANSACTION-2002", "Transaction not found"),
    TRANSACTION_EXISTS("TRANSACTION-2003", "Transaction already exists"),

    // Shipment errors
    SHIPMENT_EXISTS("SHIPMENT-2001", "Shipment already exists"),
    SHIPMENT_NOT_FOUND("SHIPMENT-2002", "Shipment not found"),

    ;

    private final String code;
    private HttpStatus httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
    private final String defaultMessage;

    ErrorCode(String code, String defaultMessage) {
        this.code = code;
        this.defaultMessage = defaultMessage;
    }

    ErrorCode(String code, HttpStatus httpStatus, String defaultMessage) {
        this.code = code;
        this.httpStatus = httpStatus;
        this.defaultMessage = defaultMessage;
    }

}

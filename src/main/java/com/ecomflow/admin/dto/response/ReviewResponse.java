package com.ecomflow.admin.dto.response;

import java.math.BigDecimal;

/**
 * DTO dữ liệu trả về cho đánh giá khách hàng.
 */
public class ReviewResponse {

    private String reviewId;
    private String orderId;
    private String productId;
    private String productName;
    private String customerName;
    private BigDecimal reviewScore;
    private String reviewTitle;
    private String reviewMessage;
    private String reviewSentiment;
    private String reviewStatus;
    private Boolean hasReply;
    private String repliedAt;
    private Boolean isPositiveReview;
    private Boolean isNeutralReview;
    private Boolean isNegativeReview;
    private Boolean isMissingComment;
    private String createdAt;

    public ReviewResponse() {
    }

    public ReviewResponse(String reviewId, String orderId, String productId, String productName,
                          String customerName, BigDecimal reviewScore, String reviewTitle,
                          String reviewMessage, String reviewSentiment, String reviewStatus,
                          Boolean hasReply, String repliedAt, Boolean isPositiveReview,
                          Boolean isNeutralReview, Boolean isNegativeReview, Boolean isMissingComment,
                          String createdAt) {
        this.reviewId = reviewId;
        this.orderId = orderId;
        this.productId = productId;
        this.productName = productName;
        this.customerName = customerName;
        this.reviewScore = reviewScore;
        this.reviewTitle = reviewTitle;
        this.reviewMessage = reviewMessage;
        this.reviewSentiment = reviewSentiment;
        this.reviewStatus = reviewStatus;
        this.hasReply = hasReply;
        this.repliedAt = repliedAt;
        this.isPositiveReview = isPositiveReview;
        this.isNeutralReview = isNeutralReview;
        this.isNegativeReview = isNegativeReview;
        this.isMissingComment = isMissingComment;
        this.createdAt = createdAt;
    }

    public String getReviewId() {
        return reviewId;
    }

    public void setReviewId(String reviewId) {
        this.reviewId = reviewId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public BigDecimal getReviewScore() {
        return reviewScore;
    }

    public void setReviewScore(BigDecimal reviewScore) {
        this.reviewScore = reviewScore;
    }

    public String getReviewTitle() {
        return reviewTitle;
    }

    public void setReviewTitle(String reviewTitle) {
        this.reviewTitle = reviewTitle;
    }

    public String getReviewMessage() {
        return reviewMessage;
    }

    public void setReviewMessage(String reviewMessage) {
        this.reviewMessage = reviewMessage;
    }

    public String getReviewSentiment() {
        return reviewSentiment;
    }

    public void setReviewSentiment(String reviewSentiment) {
        this.reviewSentiment = reviewSentiment;
    }

    public String getReviewStatus() {
        return reviewStatus;
    }

    public void setReviewStatus(String reviewStatus) {
        this.reviewStatus = reviewStatus;
    }

    public Boolean getHasReply() {
        return hasReply;
    }

    public void setHasReply(Boolean hasReply) {
        this.hasReply = hasReply;
    }

    public String getRepliedAt() {
        return repliedAt;
    }

    public void setRepliedAt(String repliedAt) {
        this.repliedAt = repliedAt;
    }

    public Boolean getIsPositiveReview() {
        return isPositiveReview;
    }

    public void setIsPositiveReview(Boolean positiveReview) {
        isPositiveReview = positiveReview;
    }

    public Boolean getIsNeutralReview() {
        return isNeutralReview;
    }

    public void setIsNeutralReview(Boolean neutralReview) {
        isNeutralReview = neutralReview;
    }

    public Boolean getIsNegativeReview() {
        return isNegativeReview;
    }

    public void setIsNegativeReview(Boolean negativeReview) {
        isNegativeReview = negativeReview;
    }

    public Boolean getIsMissingComment() {
        return isMissingComment;
    }

    public void setIsMissingComment(Boolean missingComment) {
        isMissingComment = missingComment;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}

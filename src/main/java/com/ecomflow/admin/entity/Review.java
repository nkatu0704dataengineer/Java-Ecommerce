package com.ecomflow.admin.entity;

import com.ecomflow.admin.common.BaseAuditEntity;
import com.ecomflow.admin.common.exception.BadRequestException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Lớp thực thể Review theo mô hình Java OOP thuần.
 * Quản lý đánh giá khách hàng, tích hợp 8 cờ Boolean phân tích sắc thái cảm xúc NLP.
 */
public class Review extends BaseAuditEntity {

    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private String reviewId;
    private Order order;
    private Product product;
    private String reviewStatus;
    private BigDecimal reviewScore;
    private String reviewTitle;
    private String reviewMessage;
    private String repliedAt;
    private Boolean hasReply;
    private Boolean isMissingComment;
    private Boolean hasTitleOnly;
    private Boolean hasMessageOnly;
    private Boolean isCompleteReview;
    private Boolean isPositiveReview;
    private Boolean isNeutralReview;
    private Boolean isNegativeReview;
    private String reviewSentiment;

    public Review() {
        super();
        this.reviewStatus = "PENDING";
        this.reviewScore = new BigDecimal("5.0");
        this.hasReply = false;
        this.isMissingComment = false;
        this.hasTitleOnly = false;
        this.hasMessageOnly = false;
        this.isCompleteReview = true;
        this.isPositiveReview = true;
        this.isNeutralReview = false;
        this.isNegativeReview = false;
        this.reviewSentiment = "POSITIVE";
    }

    public Review(String reviewId, Order order, Product product, BigDecimal reviewScore,
                  String reviewTitle, String reviewMessage) {
        super();
        this.reviewId = reviewId;
        this.order = order;
        this.product = product;
        this.reviewScore = reviewScore != null ? reviewScore : new BigDecimal("5.0");
        this.reviewTitle = reviewTitle;
        this.reviewMessage = reviewMessage;
        this.reviewStatus = "PUBLISHED";
        this.hasReply = false;
        analyzeSentiment();
    }

    public String getReviewId() {
        return reviewId;
    }

    public void setReviewId(String reviewId) {
        this.reviewId = reviewId;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public String getReviewStatus() {
        return reviewStatus;
    }

    public void setReviewStatus(String reviewStatus) {
        this.reviewStatus = reviewStatus;
    }

    public BigDecimal getReviewScore() {
        return reviewScore;
    }

    public void setReviewScore(BigDecimal reviewScore) {
        this.reviewScore = reviewScore;
        analyzeSentiment();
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

    public String getRepliedAt() {
        return repliedAt;
    }

    public void setRepliedAt(String repliedAt) {
        this.repliedAt = repliedAt;
    }

    public Boolean getHasReply() {
        return hasReply;
    }

    public void setHasReply(Boolean hasReply) {
        this.hasReply = hasReply;
    }

    public Boolean getIsMissingComment() {
        return isMissingComment;
    }

    public void setIsMissingComment(Boolean missingComment) {
        isMissingComment = missingComment;
    }

    public Boolean getHasTitleOnly() {
        return hasTitleOnly;
    }

    public void setHasTitleOnly(Boolean hasTitleOnly) {
        this.hasTitleOnly = hasTitleOnly;
    }

    public Boolean getHasMessageOnly() {
        return hasMessageOnly;
    }

    public void setHasMessageOnly(Boolean hasMessageOnly) {
        this.hasMessageOnly = hasMessageOnly;
    }

    public Boolean getIsCompleteReview() {
        return isCompleteReview;
    }

    public void setIsCompleteReview(Boolean completeReview) {
        isCompleteReview = completeReview;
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

    public String getReviewSentiment() {
        return reviewSentiment;
    }

    public void setReviewSentiment(String reviewSentiment) {
        this.reviewSentiment = reviewSentiment;
    }

    /**
     * Nghiệp vụ OOP: Phản hồi chăm sóc khách hàng
     */
    public void reply(String replyMessage) {
        if (replyMessage == null || replyMessage.trim().isBlank()) {
            throw new BadRequestException("Nội dung phản hồi không được để trống");
        }
        this.hasReply = true;
        this.repliedAt = LocalDateTime.now().format(TIME_FORMATTER);
        updateTimestamp();
    }

    /**
     * Phân tích sắc thái tự động dựa trên số sao đánh giá
     */
    public void analyzeSentiment() {
        double score = reviewScore != null ? reviewScore.doubleValue() : 5.0;
        this.isPositiveReview = score >= 4.0;
        this.isNeutralReview = score >= 3.0 && score < 4.0;
        this.isNegativeReview = score < 3.0;

        if (isPositiveReview) {
            this.reviewSentiment = "POSITIVE";
        } else if (isNeutralReview) {
            this.reviewSentiment = "NEUTRAL";
        } else {
            this.reviewSentiment = "NEGATIVE";
        }

        boolean hasT = reviewTitle != null && !reviewTitle.isBlank();
        boolean hasM = reviewMessage != null && !reviewMessage.isBlank();

        this.hasTitleOnly = hasT && !hasM;
        this.hasMessageOnly = !hasT && hasM;
        this.isMissingComment = !hasT && !hasM;
        this.isCompleteReview = hasT && hasM;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Review review = (Review) o;
        return Objects.equals(reviewId, review.reviewId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reviewId);
    }

    @Override
    public String toString() {
        return "Review{" +
                "reviewId='" + reviewId + '\'' +
                ", score=" + reviewScore +
                ", sentiment='" + reviewSentiment + '\'' +
                ", hasReply=" + hasReply +
                '}';
    }
}

package com.ecomflow.admin.service.impl;

import com.ecomflow.admin.common.exception.BadRequestException;
import com.ecomflow.admin.common.exception.ResourceNotFoundException;
import com.ecomflow.admin.dto.request.ReviewReplyRequest;
import com.ecomflow.admin.dto.response.EmployeeResponse;
import com.ecomflow.admin.dto.response.ReviewResponse;
import com.ecomflow.admin.entity.Employee;
import com.ecomflow.admin.entity.Review;
import com.ecomflow.admin.service.ReviewAndStaffService;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Cài đặt ReviewAndStaffService bằng Java Collections thuần trên bộ nhớ.
 */
public class ReviewAndStaffServiceImpl implements ReviewAndStaffService {

    private final Map<String, Review> reviews = new LinkedHashMap<>();
    private final Map<String, Employee> employees = new LinkedHashMap<>();

    public ReviewAndStaffServiceImpl() {
    }

    @Override
    public List<ReviewResponse> getReviews(String sentiment, Boolean hasReply, Boolean isPositive, Boolean isNegative, Boolean isNeutral) {
        return reviews.values().stream()
                .filter(r -> {
                    if (sentiment != null && !sentiment.isBlank()) {
                        if (r.getReviewSentiment() == null || !sentiment.equalsIgnoreCase(r.getReviewSentiment())) {
                            return false;
                        }
                    }
                    if (hasReply != null) {
                        if (!hasReply.equals(r.getHasReply())) {
                            return false;
                        }
                    }
                    if (isPositive != null && isPositive) {
                        if (!Boolean.TRUE.equals(r.getIsPositiveReview())) return false;
                    }
                    if (isNegative != null && isNegative) {
                        if (!Boolean.TRUE.equals(r.getIsNegativeReview())) return false;
                    }
                    if (isNeutral != null && isNeutral) {
                        if (!Boolean.TRUE.equals(r.getIsNeutralReview())) return false;
                    }
                    return true;
                })
                .map(this::mapToReviewResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ReviewResponse replyToReview(String reviewId, ReviewReplyRequest request) {
        if (request == null) {
            throw new BadRequestException("Nội dung phản hồi không được để trống");
        }
        Review review = findReviewEntityById(reviewId);
        review.reply(request.getReplyMessage());
        return mapToReviewResponse(review);
    }

    @Override
    public List<EmployeeResponse> getEmployees(String subsidiaryId) {
        return employees.values().stream()
                .filter(e -> {
                    if (subsidiaryId != null && !subsidiaryId.isBlank()) {
                        if (e.getSubsidiary() == null || !subsidiaryId.equalsIgnoreCase(e.getSubsidiary().getSubId())) {
                            return false;
                        }
                    }
                    return true;
                })
                .map(this::mapToEmployeeResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void addReview(Review review) {
        if (review != null && review.getReviewId() != null) {
            reviews.put(review.getReviewId(), review);
        }
    }

    @Override
    public void addEmployee(Employee employee) {
        if (employee != null && employee.getEmployeeId() != null) {
            employees.put(employee.getEmployeeId(), employee);
        }
    }

    @Override
    public Review findReviewEntityById(String reviewId) {
        Review review = reviews.get(reviewId);
        if (review == null) {
            throw new ResourceNotFoundException("Không tìm thấy đánh giá với mã: " + reviewId);
        }
        return review;
    }

    @Override
    public List<Review> getAllReviewEntities() {
        return new ArrayList<>(reviews.values());
    }

    @Override
    public List<Employee> getAllEmployeeEntities() {
        return new ArrayList<>(employees.values());
    }

    private ReviewResponse mapToReviewResponse(Review r) {
        String cusName = null;
        if (r.getOrder() != null && r.getOrder().getCustomer() != null) {
            cusName = r.getOrder().getCustomer().getFullName();
        }

        return new ReviewResponse(
                r.getReviewId(),
                r.getOrder() != null ? r.getOrder().getOrderId() : null,
                r.getProduct() != null ? r.getProduct().getProductId() : null,
                r.getProduct() != null ? r.getProduct().getProductName() : null,
                cusName,
                r.getReviewScore(),
                r.getReviewTitle(),
                r.getReviewMessage(),
                r.getReviewSentiment(),
                r.getReviewStatus(),
                r.getHasReply(),
                r.getRepliedAt(),
                r.getIsPositiveReview(),
                r.getIsNeutralReview(),
                r.getIsNegativeReview(),
                r.getIsMissingComment(),
                r.getCreatedAt()
        );
    }

    private EmployeeResponse mapToEmployeeResponse(Employee e) {
        return new EmployeeResponse(
                e.getEmployeeId(),
                e.getFullName(),
                e.getRole(),
                e.getSubsidiary() != null ? e.getSubsidiary().getSubId() : null,
                e.getSubsidiary() != null ? e.getSubsidiary().getSubName() : null,
                e.getSubsidiary() != null ? e.getSubsidiary().getSubCity() : null,
                e.getEmail(),
                e.getPhone(),
                e.getRecruitedAt()
        );
    }
}

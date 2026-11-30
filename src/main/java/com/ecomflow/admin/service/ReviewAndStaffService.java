package com.ecomflow.admin.service;

import com.ecomflow.admin.dto.request.ReviewReplyRequest;
import com.ecomflow.admin.dto.response.EmployeeResponse;
import com.ecomflow.admin.dto.response.ReviewResponse;
import com.ecomflow.admin.entity.Employee;
import com.ecomflow.admin.entity.Review;

import java.util.List;

/**
 * Service quản lý đánh giá khách hàng và nhân viên chi nhánh theo mô hình Java OOP thuần.
 */
public interface ReviewAndStaffService {
    List<ReviewResponse> getReviews(String sentiment, Boolean hasReply, Boolean isPositive, Boolean isNegative, Boolean isNeutral);
    ReviewResponse replyToReview(String reviewId, ReviewReplyRequest request);
    List<EmployeeResponse> getEmployees(String subsidiaryId);
    void addReview(Review review);
    void addEmployee(Employee employee);
    Review findReviewEntityById(String reviewId);
    List<Review> getAllReviewEntities();
    List<Employee> getAllEmployeeEntities();
}

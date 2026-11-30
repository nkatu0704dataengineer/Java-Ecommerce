package com.ecomflow.admin.dto.request;

/**
 * DTO yêu cầu phản hồi đánh giá của khách hàng.
 */
public class ReviewReplyRequest {

    private String replyMessage;

    public ReviewReplyRequest() {
    }

    public ReviewReplyRequest(String replyMessage) {
        this.replyMessage = replyMessage;
    }

    public String getReplyMessage() {
        return replyMessage;
    }

    public void setReplyMessage(String replyMessage) {
        this.replyMessage = replyMessage;
    }
}

package com.ecomflow.admin.dto.response;

/**
 * DTO dữ liệu trả về cho khách hàng.
 */
public class CustomerResponse {

    private String accId;
    private String cusId;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String city;
    private String district;
    private String customerRank;
    private Boolean isActive;
    private Integer accountAgeDays;
    private String createdAt;

    public CustomerResponse() {
    }

    public CustomerResponse(String accId, String cusId, String fullName, String email,
                            String phoneNumber, String city, String district, String customerRank,
                            Boolean isActive, Integer accountAgeDays, String createdAt) {
        this.accId = accId;
        this.cusId = cusId;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.city = city;
        this.district = district;
        this.customerRank = customerRank;
        this.isActive = isActive;
        this.accountAgeDays = accountAgeDays;
        this.createdAt = createdAt;
    }

    public String getAccId() {
        return accId;
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getCusId() {
        return cusId;
    }

    public void setCusId(String cusId) {
        this.cusId = cusId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getCustomerRank() {
        return customerRank;
    }

    public void setCustomerRank(String customerRank) {
        this.customerRank = customerRank;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean active) {
        isActive = active;
    }

    public Integer getAccountAgeDays() {
        return accountAgeDays;
    }

    public void setAccountAgeDays(Integer accountAgeDays) {
        this.accountAgeDays = accountAgeDays;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}

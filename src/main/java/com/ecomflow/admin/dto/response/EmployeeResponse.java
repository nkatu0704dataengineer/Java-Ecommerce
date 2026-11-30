package com.ecomflow.admin.dto.response;

/**
 * DTO dữ liệu trả về cho nhân viên chi nhánh.
 */
public class EmployeeResponse {

    private String employeeId;
    private String fullName;
    private String role;
    private String subsidiaryId;
    private String subsidiaryName;
    private String subsidiaryCity;
    private String email;
    private String phone;
    private String recruitedAt;

    public EmployeeResponse() {
    }

    public EmployeeResponse(String employeeId, String fullName, String role, String subsidiaryId,
                            String subsidiaryName, String subsidiaryCity, String email,
                            String phone, String recruitedAt) {
        this.employeeId = employeeId;
        this.fullName = fullName;
        this.role = role;
        this.subsidiaryId = subsidiaryId;
        this.subsidiaryName = subsidiaryName;
        this.subsidiaryCity = subsidiaryCity;
        this.email = email;
        this.phone = phone;
        this.recruitedAt = recruitedAt;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getSubsidiaryId() {
        return subsidiaryId;
    }

    public void setSubsidiaryId(String subsidiaryId) {
        this.subsidiaryId = subsidiaryId;
    }

    public String getSubsidiaryName() {
        return subsidiaryName;
    }

    public void setSubsidiaryName(String subsidiaryName) {
        this.subsidiaryName = subsidiaryName;
    }

    public String getSubsidiaryCity() {
        return subsidiaryCity;
    }

    public void setSubsidiaryCity(String subsidiaryCity) {
        this.subsidiaryCity = subsidiaryCity;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRecruitedAt() {
        return recruitedAt;
    }

    public void setRecruitedAt(String recruitedAt) {
        this.recruitedAt = recruitedAt;
    }
}

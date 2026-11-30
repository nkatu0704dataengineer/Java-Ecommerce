package com.ecomflow.admin.entity;

import com.ecomflow.admin.common.BaseAuditEntity;
import java.util.Objects;

/**
 * Lớp thực thể Subsidiary theo mô hình Java OOP thuần.
 * Đại diện cho chi nhánh / showroom của chuỗi bán lẻ EcomFlow.
 */
public class Subsidiary extends BaseAuditEntity {

    private String subId;
    private String subName;
    private String phoneNumber;
    private String establishmentDate;
    private String subStreet;
    private String subDistrict;
    private String subCity;

    public Subsidiary() {
        super();
    }

    public Subsidiary(String subId, String subName, String phoneNumber, String establishmentDate,
                      String subStreet, String subDistrict, String subCity) {
        super();
        this.subId = subId;
        this.subName = subName;
        this.phoneNumber = phoneNumber;
        this.establishmentDate = establishmentDate;
        this.subStreet = subStreet;
        this.subDistrict = subDistrict;
        this.subCity = subCity;
    }

    public String getSubId() {
        return subId;
    }

    public void setSubId(String subId) {
        this.subId = subId;
    }

    public String getSubName() {
        return subName;
    }

    public void setSubName(String subName) {
        this.subName = subName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEstablishmentDate() {
        return establishmentDate;
    }

    public void setEstablishmentDate(String establishmentDate) {
        this.establishmentDate = establishmentDate;
    }

    public String getSubStreet() {
        return subStreet;
    }

    public void setSubStreet(String subStreet) {
        this.subStreet = subStreet;
    }

    public String getSubDistrict() {
        return subDistrict;
    }

    public void setSubDistrict(String subDistrict) {
        this.subDistrict = subDistrict;
    }

    public String getSubCity() {
        return subCity;
    }

    public void setSubCity(String subCity) {
        this.subCity = subCity;
    }

    public String getFullAddress() {
        StringBuilder sb = new StringBuilder();
        if (subStreet != null && !subStreet.isBlank()) sb.append(subStreet);
        if (subDistrict != null && !subDistrict.isBlank()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(subDistrict);
        }
        if (subCity != null && !subCity.isBlank()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(subCity);
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Subsidiary that = (Subsidiary) o;
        return Objects.equals(subId, that.subId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(subId);
    }

    @Override
    public String toString() {
        return "Subsidiary{" +
                "subId='" + subId + '\'' +
                ", subName='" + subName + '\'' +
                ", subCity='" + subCity + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}

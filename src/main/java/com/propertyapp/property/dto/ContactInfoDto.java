package com.propertyapp.property.dto;

public class ContactInfoDto {
    private String type;
    private String name;
    private String mobileNumber;

    public ContactInfoDto(String type, String name, String mobileNumber) {
        this.type = type;
        this.name = name;
        this.mobileNumber = mobileNumber;
    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }
}
package com.propertyapp.property.entity;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.math.BigDecimal;
import java.time.LocalDate;

@Document(collection = "property_sale_detail")
public class PropertySaleDetail {

    @Id
    private String id;

    private String username;   // Buyer's username
    @Indexed(unique = true)
    private String contactNumber;   // Buyer's contact number
    @Indexed(unique = true)
    private String email;           // Buyer's email
    private BigDecimal salePrice;   // Sale price of the property
    private LocalDate saleDate;     // Date of sale
    @Field("userId")
    private String userId;			//Agents Id who sale the property.
    
    @DBRef
    private Property property;
    public PropertySaleDetail() {}

    public PropertySaleDetail(String username, String contactNumber, String email,
                               BigDecimal salePrice, LocalDate saleDate) {
        this.username = username;
        this.contactNumber = contactNumber;
        this.email = email;
        this.salePrice = salePrice;
        this.saleDate = saleDate;
    }


    public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public BigDecimal getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(BigDecimal salePrice) {
        this.salePrice = salePrice;
    }

    public LocalDate getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(LocalDate saleDate) {
        this.saleDate = saleDate;
    }

	public Property getProperty() {
		return property;
	}

	public void setProperty(Property property) {
		this.property = property;
	}
    
}

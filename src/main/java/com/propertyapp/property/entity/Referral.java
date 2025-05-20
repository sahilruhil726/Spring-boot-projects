package com.propertyapp.property.entity;

import java.util.Date;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;



@Document(collection = "referrals")
public class Referral {
    @Id
    private String id;
    
    @DBRef
    private AppUser referrer;
    
    @DBRef
    private AppUser referee;
    
    @Field("used") 
    private boolean used = false;
    
    public boolean isUsed() {
        return used;
    }

    public void setUsed(boolean used) {
        this.used = used;
    }

    
    public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public AppUser getReferrer() {
		return referrer;
	}
	public void setReferrer(AppUser referrer) {
		this.referrer = referrer;
	}
	public AppUser getReferee() {
		return referee;
	}
	public void setReferee(AppUser referee) {
		this.referee = referee;
	}
	public Date getReferralDate() {
		return referralDate;
	}
	public void setReferralDate(Date referralDate) {
		this.referralDate = referralDate;
	}

	private Date referralDate;

    
 
}

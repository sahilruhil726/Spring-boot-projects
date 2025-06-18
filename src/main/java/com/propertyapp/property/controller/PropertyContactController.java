package com.propertyapp.property.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.propertyapp.property.dto.ContactInfoDto;
import com.propertyapp.property.service.ContactService;

@RestController
@RequestMapping("/api/properties")
public class PropertyContactController {

	@Autowired
	private ContactService contactService;

	@GetMapping("/{propertyId}/inquiry-contact")
	public ContactInfoDto getInquiryContact(@PathVariable String propertyId,
			@RequestParam(value = "contactType", defaultValue = "ADMIN") String contactType) {
		return contactService.getInquiryContact(propertyId, contactType);
	}
}
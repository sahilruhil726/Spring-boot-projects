package com.propertyapp.property.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.propertyapp.property.ennum.PropertyOption;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/property-options")
public class PropertyOptionController {

	@GetMapping
	public List<PropertyOption> getAllOptions() {
		return Arrays.asList(PropertyOption.values());
	}
}
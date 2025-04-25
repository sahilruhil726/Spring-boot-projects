package com.propertyapp.property.response;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalResponseAdvice implements ResponseBodyAdvice<Object> {
	
	

    // Ensure this applies only to the classes you want
    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
    	 Class<?> declaringClass = returnType.getDeclaringClass();
         
         // ✅ Null check to avoid NullPointerException
         if (declaringClass != null) {
             String packageName = declaringClass.getPackage().getName();
             // ✅ Exclude Swagger's internal APIs from being wrapped
             if (packageName.startsWith("org.springdoc")) {
                 return false;
             }}
        return true;
    }

    @Override
    public Object beforeBodyWrite(Object body, 
                                  MethodParameter returnType, 
                                  MediaType selectedContentType, 
                                  Class<? extends HttpMessageConverter<?>> selectedConverterType, 
                                  org.springframework.http.server.ServerHttpRequest request, 
                                  org.springframework.http.server.ServerHttpResponse response) {

    	// Skip if the body is already an ApiResponse or in case of an error

        // Check if the response body is already an ApiResponse
        if (body instanceof ApiResponse) {
            return body;
        }
        // Add a check for non-2xx status indirectly
        if (response instanceof org.springframework.http.server.ServletServerHttpResponse) {
            int status = ((org.springframework.http.server.ServletServerHttpResponse) response).getServletResponse().getStatus();
            if (status < 200 || status >= 300) {
                return body; // Do not wrap non-2xx responses
            }
        }
        if (body instanceof String) {
            return body;
        }


        return new ApiResponse<>(
                HttpStatus.OK.value(),
                "Request processed successfully",
                LocalDateTime.now(),
                null, // No errors
                body  // Actual response data
        );
    }
}

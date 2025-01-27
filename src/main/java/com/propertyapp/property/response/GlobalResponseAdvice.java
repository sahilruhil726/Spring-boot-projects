package com.propertyapp.property.response;


import org.springframework.core.MethodParameter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;


import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalResponseAdvice implements ResponseBodyAdvice<Object> {

    // Ensure this applies only to the classes you want
    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        // This can be customized to exclude certain controllers or types
        return true;
    }

    @Override
    public Object beforeBodyWrite(Object body, 
                                  MethodParameter returnType, 
                                  MediaType selectedContentType, 
                                  Class<? extends HttpMessageConverter<?>> selectedConverterType, 
                                  org.springframework.http.server.ServerHttpRequest request, 
                                  org.springframework.http.server.ServerHttpResponse response) {

        // If the body is already an ApiResponse, return it as-is
        if (body instanceof ApiResponse) {
            return body;
        }

        // Create a standard response wrapping the body
        return new ApiResponse(
                HttpStatus.OK.value(),
                "Request processed successfully",
                LocalDateTime.now(),
                null,  // No errors
                body   // Data
        );
    }
}

//package com.propertyapp.property.response;
//
//import org.springframework.http.MediaType;
//import org.springframework.http.converter.HttpMessageConverter;
//import org.springframework.http.server.ServerHttpRequest;
//import org.springframework.http.server.ServerHttpResponse;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;
//
//import java.time.LocalDateTime;
//
//import org.springframework.core.MethodParameter;
//
//@RestControllerAdvice
//public class ResponseWrapperAdvice implements ResponseBodyAdvice<Object> {
//
//	@Override
//	public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
//		// Avoid wrapping byte[] responses by checking the return type
//		return !returnType.getParameterType().equals(byte[].class);
//	}
//
//	@Override
//	public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType,
//			Class<? extends HttpMessageConverter<?>> selectedConverterType, ServerHttpRequest request,
//			ServerHttpResponse response) {
//		// Skip wrapping the response if it is a byte[] (image or binary data)
//		if (body instanceof byte[]) {
//			return body; // Don't wrap byte[] in ApiResponse
//		}
//
//		// For other responses, wrap them in ApiResponse
//		return new ApiResponse<>(200, "Success", LocalDateTime.now(), null, body);
//	}
//}

package com.Ecommerce.EcommerceBackend.Controllers;

import com.Ecommerce.EcommerceBackend.Dto.ProductResponseDto;
import com.Ecommerce.EcommerceBackend.EcommerceException.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ControllerAdviser {
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ProductResponseDto> response(Exception e){
        ProductResponseDto pr=new ProductResponseDto();
        return new ResponseEntity<>(pr, HttpStatus.NOT_FOUND);
    }
}

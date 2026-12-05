package com.Ecommerce.EcommerceBackend.Dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
public class GetAllProductReqDto {
    List<Long> prodId;
}

package com.Ecommerce.EcommerceBackend.Dto;

import com.Ecommerce.EcommerceBackend.Model.Categories;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryResponse {
    private Long id;
    private String categoryName;
    public static CategoryResponse getCategory(Categories categories){
        CategoryResponse categoryResponse=new CategoryResponse();
        categoryResponse.setId(categories.getId());
        categoryResponse.setCategoryName(categories.getCategoriesName());
        return categoryResponse;
    }
}


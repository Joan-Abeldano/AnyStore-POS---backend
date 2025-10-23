package com.joan.AnyStore.POS_backend.mappers;

import com.joan.AnyStore.POS_backend.dtos.request.ProductRequest;
import com.joan.AnyStore.POS_backend.dtos.response.ProductResponse;
import com.joan.AnyStore.POS_backend.model.Product;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class ProductMapper implements BaseMapper<ProductResponse, ProductRequest, Product>{

    @Override
    public Product toEntity(ProductRequest dto) {
        return null;
    }

    @Override
    public ProductResponse toDto(Product entity) {
        return null;
    }

    @Override
    public List<ProductResponse> toDtos(List<Product> entities) {
        return List.of();
    }

    @Override
    public void updateEntity(ProductRequest request, Product entity) {

    }
}

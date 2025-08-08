package com.tarunvenkatsai.store.mappers;

import com.tarunvenkatsai.store.dtos.ProductDto;
import com.tarunvenkatsai.store.dtos.RegisterUserRequest;
import com.tarunvenkatsai.store.entities.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(source = "category.id",target = "category_id")
     ProductDto toDto(Product product);

    Product toEntity(ProductDto productDto);

    @Mapping(target = "id", ignore = true)
    void update(ProductDto productDto,@MappingTarget Product product);
}

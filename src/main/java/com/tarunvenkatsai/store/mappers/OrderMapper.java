package com.tarunvenkatsai.store.mappers;

import com.tarunvenkatsai.store.dtos.OrderDto;
import com.tarunvenkatsai.store.entities.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    OrderDto toDto(Order order);
}

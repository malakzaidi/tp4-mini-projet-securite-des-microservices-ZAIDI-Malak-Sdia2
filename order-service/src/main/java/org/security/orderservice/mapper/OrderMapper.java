package org.security.orderservice.mapper;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.security.orderservice.dto.OrderDTO;
import org.security.orderservice.model.Order;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderDTO toDTO(Order order);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "orderNumber", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "version", ignore = true)
    Order toEntity(OrderDTO orderDTO);
}

package org.example.btth.models.mappers;

import org.example.btth.models.constants.OrderStatus;
import org.example.btth.models.dto.requests.CreateOrderRequest;
import org.example.btth.models.dto.responses.OrderResponse;
import org.example.btth.models.entities.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(source = "customerName", target = "customerName")
    @Mapping(source = "amount", target = "amount")
    @Mapping(source = "privateNote", target = "privateNote")
//    @Mapping(target = "status", defaultValue = "PENDING")
//    @Mapping(target = "isDeleted", defaultValue = "false")
//    @Mapping(target = "createdAt",defaultValue = "java.time.LocalDateTime.now()")
    Order toEntity(CreateOrderRequest req);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "customerName", target = "customerName")
    @Mapping(source = "amount", target = "amount")
    @Mapping(source = "status", target = "status")
    @Mapping(source = "createdAt", target = "createdAt")
    OrderResponse toResponse(Order order);



}

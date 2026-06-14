package com.minicommercecampus.orderservice;

import com.minicommercecampus.orderservice.exception.InsufficientStockException;
import com.minicommercecampus.orderservice.exception.OrderCannotbeCancelledException;
import com.minicommercecampus.orderservice.exception.OrderCannotbePaidException;
import com.minicommercecampus.orderservice.exception.ProductUnavailableException;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final CatalogClient CatalogClient;

    public OrderService(OrderRepository orderRepository, CatalogClient catalogClient) {
        this.CatalogClient = catalogClient;
        this.orderRepository = orderRepository;
    }

    public OrderResponse cancelOrder(Long id) {
        Order order = orderRepository.findByIdWithItems(id)
            .orElseThrow(() -> new RuntimeException("Order not found"));
        
        if (order.getStatus().name().equalsIgnoreCase("PAID")){
            throw new OrderCannotbeCancelledException("Pesanan sudah dibayar.");
        }
        
        for (OrderItem item : order.getItems()){
            CatalogClient.increaseStock(item.getProductId(), item.getQuantity());
        }
            
        order.setStatus(Order.OrderStatus.CANCELLED);
        orderRepository.save(order);
        return getOrderById(id);
    }

    public OrderResponse payOrder(Long id) {
        Order order = orderRepository.findByIdWithItems(id)
            .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.getStatus().name().equalsIgnoreCase("PAID")) {
            throw new OrderCannotbePaidException("Pesanan sudah dibayar");
        }
        if (order.getStatus().name().equalsIgnoreCase("CANCELLED")) {
            throw new OrderCannotbePaidException("Pesanan sudah dibatalkan");
        }

        order.setStatus(Order.OrderStatus.PAID);
        orderRepository.save(order);
        return getOrderById(id);
    }

    public OrderResponse getOrderById(Long id) {
        Order order = orderRepository.findByIdWithItems(id)
            .orElseThrow(() -> new RuntimeException("Order not found"));

        BigDecimal totalPrice = order.getItems().stream()
            .map(OrderItem::getSubTotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        return new OrderResponse(
            order.getId(),
            order.getCustomerName(),
            order.getEmail(),
            order.getItems().stream()
                .map(oi -> new OrderItemResponse(oi.getProductId(), oi.getProductName(), oi.getUnitPrice(), oi.getQuantity(), oi.getSubTotal()))
                .toList(),
            totalPrice,
            order.getStatus().name()
        );
    }

    public List<OrderResponse> getOrders() {
        return orderRepository.findAllWithItems().stream()
            .map(order -> new OrderResponse(
                order.getId(),
                order.getCustomerName(),
                order.getEmail(),
                order.getItems().stream()
                    .map(oi -> new OrderItemResponse(
                        oi.getProductId(),
                        oi.getProductName(),
                        oi.getUnitPrice(),
                        oi.getQuantity(),
                        oi.getSubTotal()
                    ))
                    .toList(),
                order.getItems().stream()
                    .map(OrderItem::getSubTotal)
                    .reduce(BigDecimal.ZERO, BigDecimal::add),
                order.getStatus().name()
            ))
            .toList();
    }

    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request) {
        Order order = new Order(
            request.getCustomerName(),
            request.getEmail()
        );
        
        BigDecimal totalPrice = BigDecimal.ZERO;
        
        for (CreateOrderItemRequest itemRequest : request.getOrderItems()) {
            CatalogProductResponse productResponse = CatalogClient.getProductById(itemRequest.getProductId());
            
            if (!"Active".equals(productResponse.getStatus())) {
                throw new ProductUnavailableException(productResponse.getName());
            }

            if (productResponse.getStock() < itemRequest.getQuantity()) {
                throw new InsufficientStockException(productResponse.getName());
            }

            CatalogClient.decreaseStock(itemRequest.getProductId(), itemRequest.getQuantity());

            BigDecimal subTotal = productResponse.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            
            OrderItem orderItem = new OrderItem(
                itemRequest.getProductId(),
                productResponse.getName(),
                itemRequest.getQuantity(),
                subTotal,
                productResponse.getPrice()
            );
            order.addOrderItem(orderItem);
            totalPrice = totalPrice.add(subTotal);
        }
        Order savedOrder = orderRepository.save(order);
        return new OrderResponse(
            savedOrder.getId(),
            savedOrder.getCustomerName(),
            savedOrder.getEmail(),
            savedOrder.getItems().stream()
                .map(oi -> new OrderItemResponse(oi.getProductId(), oi.getProductName(), oi.getUnitPrice(), oi.getQuantity(), oi.getSubTotal()))
                .toList(),
            totalPrice,
            savedOrder.getStatus().name()
        );    
    }
}

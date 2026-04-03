package com.doan.CCPawVerse.service;

import com.doan.CCPawVerse.dto.OrderDTO;
import com.doan.CCPawVerse.dto.OrderItemDTO;
import com.doan.CCPawVerse.dto.OrderRequest;
import com.doan.CCPawVerse.entity.*;
import com.doan.CCPawVerse.exception.ResourceNotFoundException;
import com.doan.CCPawVerse.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    public List<OrderDTO> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId, Sort.by(Sort.Direction.DESC, "createdAt"))
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public OrderDTO getOrderById(Long orderId, Long userId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        if (!order.getUser().getId().equals(userId)) {
            throw new RuntimeException("Access denied");
        }

        return convertToDTO(order);
    }

    @Transactional
    public OrderDTO createOrder(Long userId, OrderRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart is empty"));

        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        // Check stock availability
        for (CartItem cartItem : cart.getItems()) {
            Product product = cartItem.getProduct();
            if (product.getStock() < cartItem.getQuantity()) {
                throw new RuntimeException("Insufficient stock for product: " + product.getName());
            }
        }

        // Calculate amounts
        BigDecimal subtotal = cart.getTotalAmount();
        BigDecimal discountAmount = BigDecimal.ZERO;

        if (request.getDiscountCode() != null && !request.getDiscountCode().isEmpty()) {
            if (request.getDiscountCode().equalsIgnoreCase("PAWVERSE10")) {
                discountAmount = subtotal.multiply(BigDecimal.valueOf(0.10));
            } else if (request.getDiscountCode().equalsIgnoreCase("PAWVERSE20")) {
                discountAmount = subtotal.multiply(BigDecimal.valueOf(0.20));
            }
        }

        BigDecimal finalAmount = subtotal.add(request.getShippingFee()).subtract(discountAmount);

        // Create order
        Order order = new Order();
        order.setUser(user);
        order.setTotalAmount(finalAmount);
        order.setShippingFee(request.getShippingFee());
        order.setDiscountAmount(discountAmount);
        order.setDiscountCode(request.getDiscountCode());
        order.setShippingAddress(request.getShippingAddress());
        order.setPhone(request.getPhone());
        order.setCustomerName(request.getCustomerName());
        order.setNote(request.getNote());
        order.setStatus(Order.OrderStatus.PENDING);

        // Create order items
        for (CartItem cartItem : cart.getItems()) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setProductName(cartItem.getProduct().getName());
            orderItem.setProductPrice(cartItem.getProduct().getPrice());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setProductImage(cartItem.getProduct().getImage());
            order.getItems().add(orderItem);

            // Update product stock and sold count
            Product product = cartItem.getProduct();
            product.setStock(product.getStock() - cartItem.getQuantity());
            product.setSold(product.getSold() + cartItem.getQuantity());
            productRepository.save(product);
        }

        Order savedOrder = orderRepository.save(order);

        // Clear cart
        cartItemRepository.deleteAll(cart.getItems());
        cart.getItems().clear();
        cartRepository.save(cart);

        return convertToDTO(savedOrder);
    }

    private OrderDTO convertToDTO(Order order) {
        return OrderDTO.builder()
                .id(order.getId())
                .status(order.getStatus().name())
                .statusDisplay(order.getStatus().getDisplayName())
                .totalAmount(order.getTotalAmount())
                .shippingFee(order.getShippingFee())
                .discountAmount(order.getDiscountAmount())
                .discountCode(order.getDiscountCode())
                .finalAmount(order.getTotalAmount())
                .shippingAddress(order.getShippingAddress())
                .phone(order.getPhone())
                .customerName(order.getCustomerName())
                .note(order.getNote())
                .createdAt(order.getCreatedAt())
                .items(order.getItems().stream().map(this::convertItemToDTO).collect(Collectors.toList()))
                .build();
    }

    private OrderItemDTO convertItemToDTO(OrderItem item) {
        return OrderItemDTO.builder()
                .id(item.getId())
                .productId(item.getProduct().getId())
                .productName(item.getProductName())
                .productImage(item.getProductImage())
                .productPrice(item.getProductPrice())
                .quantity(item.getQuantity())
                .subtotal(item.getSubtotal())
                .build();
    }
}

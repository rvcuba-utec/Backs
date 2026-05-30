package com.example.project.service;

import com.example.project.dto.OrderRequest;
import com.example.project.dto.OrderResponse;
import com.example.project.enums.Status;
import com.example.project.exception.ResourceNotFoundException;
import com.example.project.model.Order;
import com.example.project.model.User;
import com.example.project.repository.OrderRepository;
import com.example.project.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ModelMapper modelMapper;
    private final UserRepository userRepository;

    public OrderResponse createOrder(OrderRequest request) {
        User user = userRepository
            .findById(request.getUserId())
            .orElseThrow(() ->
                new ResourceNotFoundException("Usuario no encontrado")
            );

        Order newOrder = new Order();
        newOrder.setDescription(request.getDescription());
        newOrder.setTotalAmount(request.getTotalAmount());

        // 3. Enlazar la relación administrada por JPA
        newOrder.setUser(user);

        // 4. Salvar (Aquí forzará un INSERT limpio en Postgres)
        Order savedOrder = orderRepository.save(newOrder);

        // 5. Retornar la respuesta mapeada
        return modelMapper.map(savedOrder, OrderResponse.class);
    }
}

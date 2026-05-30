package com.example.project.service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public OrderResponse createOrder(OrderRequest request) {
        // 1. Buscar al usuario
        User user = userRepository
            .findById(request.getUserId())
            .orElseThrow(() ->
                new ResourceNotFoundException("Usuario no encontrado")
            );

        // 2. Crear la instancia de la Orden
        Order order = new Order();
        order.setUser(user);
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);

        List<OrderItem> orderItems = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        // 3. Procesar cada ítem del carrito
        for (OrderItemRequest itemDto : request.getItems()) {
            Product product = productRepository
                .findById(itemDto.getProductId())
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Producto no encontrado: " + itemDto.getProductId()
                    )
                );

            // VALIDAR STOCK
            if (product.getStock() < itemDto.getQuantity()) {
                throw new RuntimeException(
                    "Stock insuficiente para: " + product.getName()
                );
            }

            // ACTUALIZAR STOCK DEL PRODUCTO
            product.setStock(product.getStock() - itemDto.getQuantity());
            productRepository.save(product);

            // CREAR EL ÍTEM DE LA ORDEN
            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setQuantity(itemDto.getQuantity());
            orderItem.setPrice(product.getPrice());
            orderItem.setOrder(order);

            orderItems.add(orderItem);

            // SUMAR AL TOTAL: total = total + (precio * cantidad)
            BigDecimal subtotal = product
                .getPrice()
                .multiply(new BigDecimal(itemDto.getQuantity()));
            total = total.add(subtotal);
        }

        order.setItems(orderItems);
        order.setTotal(total);

        Order savedOrder = orderRepository.save(order);

        // Mapear a respuesta (puedes ajustar el ModelMapper para que traiga el nombre del usuario)
        OrderResponse response = modelMapper.map(
            savedOrder,
            OrderResponse.class
        );
        response.setUserName(user.getName());
        return response;
    }
}

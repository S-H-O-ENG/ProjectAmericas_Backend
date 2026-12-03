        package com.betancourt.backend.dto.pedidos;
        import com.betancourt.backend.domain.enums.EstadoPedido;

        public record PedidosRequestDTO(
                String nombre,
                String apellido,
                String rol,
                String proveedor,
                String repuesto,
                Integer cantidad,
                String importancia,
                String metodopago,
                EstadoPedido EstadoPedido
        ) {
        }
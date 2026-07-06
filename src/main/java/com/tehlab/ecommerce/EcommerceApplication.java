package com.tehlab.ecommerce;


import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.tehlab.ecommerce.model.Categoria;
import com.tehlab.ecommerce.model.Producto;
import com.tehlab.ecommerce.service.Pedido;
import com.tehlab.ecommerce.service.CategoriaService;


@SpringBootApplication
public class EcommerceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcommerceApplication.class, args);
	}


    @Bean
    CommandLineRunner cargarDatos(CategoriaService categoriaService,
                                  Pedido pedidoService) {
        return args -> {
            if (categoriaService.listarTodas().isEmpty()) {
        
                
                Categoria cafe = categoriaService.guardar(
                    new Categoria(null, "Café", "Bebidas calientes y frías"));
                Categoria pasteleria = categoriaService.guardar(
                    new Categoria(null, "Pastelería", "Medialunas, tortas y cookies"));
                Categoria sandwiches = categoriaService.guardar(
                    new Categoria(null, "Sandwiches", "Tostados y bocadillos"));
               

                pedidoService.guardarProducto(new Producto(null, "Latte art clásico",
                    4.50, 30, "https://images.unsplash.com/photo-1495474472287-4d71bcdd2085?auto=format&fit=crop&w=800&q=80", cafe));
                pedidoService.guardarProducto(new Producto(null, "Cappuccino",
                    3.80, 40, "https://images.unsplash.com/photo-1618576230663-9714aecfb99a?q=80&w=387&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D", cafe));
                pedidoService.guardarProducto(new Producto(null, "Té",
                    2.90, 25, "https://images.unsplash.com/photo-1571934811356-5cc061b6821f?q=80&w=867&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D", cafe));
                pedidoService.guardarProducto(new Producto(null, "Jugo natural de naranja",
                    3.20, 20, "https://images.unsplash.com/photo-1600271886742-f049cd451bba?q=80&w=387&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D", cafe));

                pedidoService.guardarProducto(new Producto(null, "Croissant",
                    3.50, 18, "https://plus.unsplash.com/premium_photo-1692809723031-98c72b1871c7?q=80&w=387&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D", pasteleria));
                pedidoService.guardarProducto(new Producto(null, "Torta de chocolate",
                    5.20, 15, "https://images.unsplash.com/photo-1578985545062-69928b1d9587?auto=format&fit=crop&w=800&q=80", pasteleria));
                pedidoService.guardarProducto(new Producto(null, "Cookies",
                    2.40, 22, "https://images.unsplash.com/photo-1622467827417-bbe2237067a9?q=80&w=774&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D", pasteleria));

                pedidoService.guardarProducto(new Producto(null, "Croissant de jamón y queso",
                    6.90, 16, "https://plus.unsplash.com/premium_photo-1692913216152-790e80ddc9e8?q=80&w=387&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D", sandwiches));
                pedidoService.guardarProducto(new Producto(null, "Tostado de jamón y queso",
                    5.70, 20, "https://images.unsplash.com/photo-1641848421637-713a3eb9c6cc?q=80&w=870&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D", sandwiches));
                pedidoService.guardarProducto(new Producto(null, "Avocado Toast",
                    3.00, 14, "https://images.unsplash.com/photo-1687276287139-88f7333c8ca4?q=80&w=464&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D", sandwiches));
              

            }
        };
    }
}

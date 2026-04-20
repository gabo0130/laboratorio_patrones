package com.universidad.tienda;

import com.universidad.tienda.composite.Categoria;
import com.universidad.tienda.servicio.TiendaServicio;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TiendaApp {

    public static void main(String[] args) {
        SpringApplication.run(TiendaApp.class, args);
    }

    @Bean
    CommandLineRunner demo(TiendaServicio tiendaServicio) {
        return args -> {
            System.out.println("=== DEMO PATRON ADAPTER ===");
            boolean pagoPaypal = tiendaServicio.procesarCompraConPasarela("paypal", 120.0, "USD");
            boolean pagoStripe = tiendaServicio.procesarCompraConPasarela("stripe", 240.0, "EUR");
            System.out.println("Resultado PayPal: " + pagoPaypal);
            System.out.println("Resultado Stripe: " + pagoStripe);

            System.out.println();
            System.out.println("=== DEMO PATRON COMPOSITE ===");
            Categoria catalogo = tiendaServicio.construirCatalogoDemo();
            tiendaServicio.imprimirCatalogo(catalogo);
            System.out.println("Precio total catalogo: " + catalogo.calcularPrecio());
        };
    }
}

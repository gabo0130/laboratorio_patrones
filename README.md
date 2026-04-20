# Tienda Patrones Estructurales

Proyecto Spring Boot que implementa dos patrones estructurales:
- Adapter
- Composite

## Estructura del proyecto

- src/main/java/com/universidad/tienda/adapter
  - PasarelaPago (Target)
  - PayPalAPI, StripeAPI (Adaptees)
  - PayPalAdapter, StripeAdapter (Adapters)
- src/main/java/com/universidad/tienda/composite
  - ItemCatalogo (Component)
  - Producto (Leaf)
  - Categoria (Composite)
- src/main/java/com/universidad/tienda/servicio
  - TiendaServicio (orquestacion)
- src/main/java/com/universidad/tienda/TiendaApp.java

## Requisitos

- Java 17+
- Maven 3.8+

## Ejecutar aplicacion

```bash
mvn spring-boot:run
```

## Ejecutar pruebas

```bash
mvn test
```

## Compilar paquete

```bash
mvn clean package
```

## Explicacion breve de patrones

- Adapter: permite unificar APIs externas incompatibles (PayPal y Stripe) bajo la interfaz PasarelaPago.
- Composite: permite tratar productos individuales y categorias de productos de forma uniforme mediante ItemCatalogo.

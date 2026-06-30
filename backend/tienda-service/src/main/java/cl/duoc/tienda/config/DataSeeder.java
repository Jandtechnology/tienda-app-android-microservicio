package cl.duoc.tienda.config;

import cl.duoc.tienda.model.Producto;
import cl.duoc.tienda.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner cargarProductos(ProductoRepository productoRepository) {
        return args -> {
            if (productoRepository.count() > 0) {
                return;
            }

            productoRepository.saveAll(List.of(
                    new Producto(
                            "Notebook Estudiante 14",
                            "Notebook liviano para clases, tareas y programación básica.",
                            new BigDecimal("459990"),
                            8,
                            "Computación",
                            "https://picsum.photos/seed/notebook/600/400"
                    ),
                    new Producto(
                            "Mouse Inalámbrico",
                            "Mouse cómodo para trabajo diario y laboratorio.",
                            new BigDecimal("12990"),
                            25,
                            "Accesorios",
                            "https://picsum.photos/seed/mouse/600/400"
                    ),
                    new Producto(
                            "Teclado Mecánico Compacto",
                            "Teclado compacto con switches mecánicos.",
                            new BigDecimal("39990"),
                            12,
                            "Accesorios",
                            "https://picsum.photos/seed/teclado/600/400"
                    ),
                    new Producto(
                            "Audífonos Bluetooth",
                            "Audífonos inalámbricos con estuche de carga.",
                            new BigDecimal("24990"),
                            18,
                            "Audio",
                            "https://picsum.photos/seed/audifonos/600/400"
                    )
            ));
        };
    }
}

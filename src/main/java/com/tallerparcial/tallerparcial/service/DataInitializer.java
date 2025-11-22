package com.tallerparcial.tallerparcial.service;

import com.tallerparcial.tallerparcial.model.Comentarios;
import com.tallerparcial.tallerparcial.model.Producto;
import com.tallerparcial.tallerparcial.model.Usuario;
import com.tallerparcial.tallerparcial.Repository.ComentariosRepository;
import com.tallerparcial.tallerparcial.Repository.ProductoRepository;
import com.tallerparcial.tallerparcial.Repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate; 
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@Configuration
public class DataInitializer {

    private final PasswordEncoder passwordEncoder;
    private final UsuarioRepository usuarioRepository;
    private final ProductoRepository productoRepository;
    private final ComentariosRepository comentariosRepository;

    public DataInitializer(PasswordEncoder passwordEncoder, 
                           UsuarioRepository usuarioRepository,
                           ProductoRepository productoRepository, 
                           ComentariosRepository comentariosRepository) {
        this.passwordEncoder = passwordEncoder;
        this.usuarioRepository = usuarioRepository;
        this.productoRepository = productoRepository;
        this.comentariosRepository = comentariosRepository;
    }

    @Bean
    CommandLineRunner initData() {
        return args -> {
            if (usuarioRepository.count() == 0) {
                System.out.println("--- INICIALIZACIÓN DE DATOS ---");
                
                List<Usuario> initialUsers = loadInitialUsers();
                
                List<Producto> products = loadInitialProducts();
                Map<String, Producto> productMap = products.stream()
                        .collect(Collectors.toMap(Producto::getNombre, p -> p));
                
                loadInitialComments(productMap, initialUsers);
                
                System.out.println("--- Carga de datos inicial completa ---");
            }
        };
    }
    
 
    private List<Usuario> loadInitialUsers() {
        System.out.println("Cargando 5 usuarios iniciales...");
        
        List<Usuario> users = new ArrayList<>();
        
        Usuario u1 = new Usuario();
        u1.setNombre("Juan Pérez");
        u1.setCorreoElectronico("juan.perez@email.com");
        u1.setContraseña(passwordEncoder.encode("Qwerty123")); 
        u1.setDireccion("Carrera 45 #10-20"); 
        u1.setMetodoDePago("Tarjeta de crédito");
        users.add(u1);

        Usuario u2 = new Usuario();
        u2.setNombre("Ana Gómez");
        u2.setCorreoElectronico("ana.gomez@email.com");
        u2.setContraseña(passwordEncoder.encode("Pass456")); 
        u2.setDireccion("Calle 21 #35-50"); 
        u2.setMetodoDePago("PayPal"); 
        users.add(u2);
        
        Usuario u3 = new Usuario();
        u3.setNombre("Carlos Ruiz"); 
        u3.setCorreoElectronico("carlos.ruiz@email.com"); 
        u3.setContraseña(passwordEncoder.encode("Segura789"));
        u3.setDireccion("Avenida Principal #100"); 
        u3.setMetodoDePago("Transferencia bancaria");
        users.add(u3);
        
        
        Usuario u4 = new Usuario();
        u4.setNombre("Sofía Martínez"); 
        u4.setCorreoElectronico("sofia.martinez@email.com"); 
        u4.setContraseña(passwordEncoder.encode("Clave987")); 
        u4.setDireccion("Calle 8 #20-30"); 
        u4.setMetodoDePago("Efectivo"); 
        users.add(u4);
        
        
        Usuario u5 = new Usuario();
        u5.setNombre("Diego Fernández"); 
        u5.setCorreoElectronico("diego.fernandez@email.com"); 
       u5.setContraseña(passwordEncoder.encode("Contra654")); 
        u5.setDireccion("Carrera 77 #40-60"); 
        u5.setMetodoDePago("Tarjeta débito");
        users.add(u5);
        
        return usuarioRepository.saveAll(users);
    }
    
   
    private List<Producto> loadInitialProducts() {
        System.out.println("Cargando 50 productos iniciales...");
        
        List<Producto> products = new ArrayList<>();
        
        
        products.add(createProduct("Laptop", "Portátil con pantalla Full HD y SSD de 512GB", 89999, 10));
        products.add(createProduct("Smartphone", "Teléfono con cámara de 108MP y carga rápida", 49950, 20));
        products.add(createProduct("Tablet", "Dispositivo con pantalla táctil de 10 pulgadas", 29999, 15));
        products.add(createProduct("Auriculares", "Audífonos inalámbricos con cancelación de ruido", 12999, 25));
        products.add(createProduct("Teclado", "Teclado mecánico con iluminación RGB", 8999, 30));
        products.add(createProduct("Mouse", "Ratón inalámbrico con sensor óptico de alta precisión", 5999, 50));
        products.add(createProduct("Monitor", "Pantalla LED 4K de 27 pulgadas", 49900, 12));
        products.add(createProduct("Impresora", "Láser multifuncional con Wi-Fi", 17999, 18));
        products.add(createProduct("Cámara", "Cámara digital con lente profesional", 79999, 8));
        products.add(createProduct("Smartwatch", "Reloj inteligente con GPS y monitoreo cardíaco", 19999, 22));
        products.add(createProduct("Silla Gamer", "Silla ergonómica ajustable con soporte lumbar", 29999, 14));
        products.add(createProduct("Microondas", "Horno microondas con múltiples funciones", 12999, 40));
        products.add(createProduct("Refrigerador", "Frigorífico doble puerta con sistema No Frost", 119999, 5));
        products.add(createProduct("Lavadora", "Lavadora automática con capacidad de 10kg", 59999, 7));
        products.add(createProduct("Cafetera", "Cafetera express con vaporizador de leche", 14999, 35));
        products.add(createProduct("Drone", "Drone con cámara 4K y estabilizador", 69999, 9));
        products.add(createProduct("Bocina Bluetooth", "Altavoz portátil con sonido envolvente", 8999, 33));
        products.add(createProduct("Videocámara", "Videocámara profesional con grabación en 4K", 99999, 6));
        products.add(createProduct("TV LED", "Televisor inteligente de 55 pulgadas con HDR", 74999, 11));
        products.add(createProduct("Batería Externa", "Batería de 20000mAh con carga rápida", 3999, 45));
        products.add(createProduct("Disco Duro", "Disco duro externo de 2TB", 12999, 28));
        products.add(createProduct("Memoria USB", "Pendrive de 128GB", 2999, 60));
        products.add(createProduct("Router", "Router Wi-Fi 6 de alta velocidad", 19999, 16));
        products.add(createProduct("Joystick", "Control inalámbrico para videojuegos", 7999, 20));
        products.add(createProduct("Fuente de Poder", "Fuente de alimentación para PC de 750W", 8999, 17));
        products.add(createProduct("SSD", "Unidad de almacenamiento SSD de 1TB", 14999, 32));
        products.add(createProduct("Altavoces", "Par de bocinas estéreo con subwoofer", 13999, 23));
        products.add(createProduct("Webcam", "Cámara web Full HD con micrófono integrado", 6999, 37));
        products.add(createProduct("Procesador", "CPU Intel i7 de última generación", 34999, 9));
        products.add(createProduct("Motherboard", "Placa base compatible con procesadores modernos", 19999, 13));
        products.add(createProduct("Memoria RAM", "Módulo de RAM DDR4 de 16GB", 7999, 41));
        products.add(createProduct("Fuente Solar", "Panel solar portátil con batería integrada", 24999, 4));
        products.add(createProduct("Control Remoto", "Mando universal para TV y dispositivos", 2499, 50));
        products.add(createProduct("Termostato", "Termostato digital programable", 9999, 22));
        products.add(createProduct("Smart Lock", "Cerradura electrónica con huella digital", 19999, 6));
        products.add(createProduct("Proyector", "Proyector LED con resolución Full HD", 29999, 12));
        products.add(createProduct("Switch Ethernet", "Switch de red de 8 puertos", 5999, 38));
        products.add(createProduct("Reloj Digital", "Reloj inteligente con pantalla AMOLED", 8999, 26));
        products.add(createProduct("Luces LED", "Tiras LED RGB con control remoto", 3999, 55));
        products.add(createProduct("Estabilizador", "Estabilizador de voltaje para dispositivos electrónicos", 15999, 10));
        products.add(createProduct("Cargador Inalámbrico", "Base de carga inalámbrica rápida", 4999, 30));
        products.add(createProduct("HDD Externo", "Disco duro portátil de 4TB", 17999, 15));
        products.add(createProduct("Micrófono", "Micrófono profesional para grabación", 14999, 7));
        products.add(createProduct("Altavoz Inteligente", "Asistente de voz con altavoz integrado", 12999, 20));
        products.add(createProduct("Antena Wi-Fi", "Amplificador de señal inalámbrico", 7999, 33));
        products.add(createProduct("Climatizador", "Aire acondicionado portátil con control remoto", 29999, 5));
        products.add(createProduct("Raspberry Pi", "Kit de desarrollo con Raspberry Pi 4", 12999, 19));
        products.add(createProduct("Capturadora", "Placa de captura de video en alta resolución", 19999, 8));
        products.add(createProduct("Smart Plug", "Enchufe inteligente compatible con asistentes virtuales", 3999, 42));
        products.add(createProduct("Timbre Inteligente", "Timbre con cámara y conexión a Wi-Fi", 14999, 10));

        return productoRepository.saveAll(products);
    }
    
   
    private Producto createProduct(String nombre, String descripcion, double precio, int stock) {
        Producto p = new Producto();
        p.setNombre(nombre);
        p.setDescripcion(descripcion);
        p.setPrecio(precio);
        p.setStock(stock);
        return p;
    }
    
  
    private void loadInitialComments(Map<String, Producto> productMap, List<Usuario> initialUsers) {
        System.out.println("Cargando 50 comentarios iniciales...");
        
        Map<String, Usuario> userCache = initialUsers.stream()
                .collect(Collectors.toMap(Usuario::getNombre, u -> u));
        
        List<Comentarios> comments = new ArrayList<>();
        
        comments.add(createComment(productMap, userCache, "Laptop", "Juan Pérez", "Excelente rendimiento; muy rápida. ¡Me encanta!", "2025-05-01"));
        comments.add(createComment(productMap, userCache, "Smartphone", "Ana Gómez", "Buena cámara pero la batería dura poco.", "2025-05-03"));
        comments.add(createComment(productMap, userCache, "Tablet", "Carlos Ruiz", "No me gustó; pantalla de baja calidad.", "2025-05-05"));
        comments.add(createComment(productMap, userCache, "Auriculares", "Sofía Martínez", "Sonido aceptable pero el material parece frágil.", "2025-05-06"));
        comments.add(createComment(productMap, userCache, "Teclado", "Diego Fernández", "Muy buen teclado mecánico; excelente respuesta.", "2025-05-08"));
        comments.add(createComment(productMap, userCache, "Mouse", "Ana Gómez", "El sensor no es tan preciso como esperaba.", "2025-05-10"));
        comments.add(createComment(productMap, userCache, "Monitor", "Carlos Ruiz", "Colores vibrantes y buena resolución. Muy satisfecho.", "2025-05-12"));
        comments.add(createComment(productMap, userCache, "Impresora", "Juan Pérez", "Tarda mucho en imprimir; no me convence.", "2025-05-13"));
        comments.add(createComment(productMap, userCache, "Cámara", "Sofía Martínez", "Increíble calidad de imagen; fotos súper nítidas.", "2025-05-15"));
        comments.add(createComment(productMap, userCache, "Smartwatch", "Diego Fernández", "Buena batería; pero la pantalla no es muy brillante.", "2025-05-18"));
        comments.add(createComment(productMap, userCache, "Silla Gamer", "Lucía Rodríguez", "Comodidad espectacular; perfecto para largas sesiones de juego.", "2025-05-20"));
        comments.add(createComment(productMap, userCache, "Microondas", "Andrés Ramírez", "Calienta bien pero hace mucho ruido.", "2025-05-22"));
        comments.add(createComment(productMap, userCache, "Refrigerador", "María García", "Espacioso y enfría rápido; muy recomendado.", "2025-05-24"));
        comments.add(createComment(productMap, userCache, "Lavadora", "Javier Martínez", "Lava bien pero el ciclo es muy largo.", "2025-05-26"));
        comments.add(createComment(productMap, userCache, "Cafetera", "Carolina López", "Hace café delicioso; fácil de usar.", "2025-05-28"));
        comments.add(createComment(productMap, userCache, "Drone", "Daniel Castro", "Muy divertido pero la batería dura poco.", "2025-05-30"));
        comments.add(createComment(productMap, userCache, "Bocina Bluetooth", "Paola Herrera", "Sonido potente y buena conexión Bluetooth.", "2025-06-01"));
        comments.add(createComment(productMap, userCache, "Videocámara", "Esteban Rojas", "Perfecta para grabaciones profesionales.", "2025-06-03"));
        comments.add(createComment(productMap, userCache, "TV LED", "Fernanda Sánchez", "Imagen excelente pero el sonido podría mejorar.", "2025-06-05"));
        comments.add(createComment(productMap, userCache, "Batería Externa", "Camilo Torres", "Carga bien pero es un poco pesada.", "2025-06-07"));
        comments.add(createComment(productMap, userCache, "Disco Duro", "Gabriela Suárez", "Gran capacidad de almacenamiento; funciona rápido.", "2025-06-09"));
        comments.add(createComment(productMap, userCache, "Memoria USB", "Raúl Espinosa", "Buen tamaño pero la velocidad de transferencia es baja.", "2025-06-11"));
        comments.add(createComment(productMap, userCache, "Router", "Verónica Mendoza", "Señal potente; cubre toda la casa.", "2025-06-13"));
        comments.add(createComment(productMap, userCache, "Joystick", "Fabio Jiménez", "Comodo y resistente; ideal para gaming.", "2025-06-15"));
        comments.add(createComment(productMap, userCache, "Fuente de Poder", "Ricardo Vargas", "Funciona bien pero los cables son muy cortos.", "2025-06-17"));
        comments.add(createComment(productMap, userCache, "SSD", "Silvia Gómez", "Velocidad increíble; mi PC va mucho más rápido ahora.", "2025-06-19"));
        comments.add(createComment(productMap, userCache, "Altavoces", "Martín Aguilar", "Sonido envolvente; muy buena compra.", "2025-06-21"));
        comments.add(createComment(productMap, userCache, "Webcam", "Valentina Pérez", "Imagen clara pero el micrófono es deficiente.", "2025-06-23"));
        comments.add(createComment(productMap, userCache, "Procesador", "José Ramírez", "Rendimiento impecable; ideal para gaming y diseño.", "2025-06-25"));
        comments.add(createComment(productMap, userCache, "Motherboard", "Natalia Correa", "Buenas prestaciones pero la instalación fue complicada.", "2025-06-27"));
        comments.add(createComment(productMap, userCache, "Memoria RAM", "Julio Fernández", "Expande muy bien el rendimiento del sistema.", "2025-06-29"));
        comments.add(createComment(productMap, userCache, "Fuente Solar", "Amanda Castro", "Energía confiable pero la batería es pequeña.", "2025-07-01"));
        comments.add(createComment(productMap, userCache, "Control Remoto", "Pedro Duarte", "Fácil de usar; reconoce muchos dispositivos.", "2025-07-03"));
        comments.add(createComment(productMap, userCache, "Termostato", "Isabela Medina", "Regula bien la temperatura; intuitivo de usar.", "2025-07-05"));
        comments.add(createComment(productMap, userCache, "Smart Lock", "Oscar Rodríguez", "Seguridad y tecnología en un solo dispositivo.", "2025-07-07"));
        comments.add(createComment(productMap, userCache, "Proyector", "Cristina Vargas", "Imagen nítida pero requiere una sala oscura.", "2025-07-09"));
        comments.add(createComment(productMap, userCache, "Switch Ethernet", "Mario Hernández", "Buena velocidad de conexión; estable.", "2025-07-11"));
        comments.add(createComment(productMap, userCache, "Reloj Digital", "Sofía Ramírez", "Pantalla atractiva pero la batería dura poco.", "2025-07-13"));
        comments.add(createComment(productMap, userCache, "Luces LED", "Andrea Gutiérrez", "Buenas opciones de colores; buen diseño.", "2025-07-15"));
        comments.add(createComment(productMap, userCache, "Estabilizador", "Pablo Medina", "Protege bien contra variaciones de voltaje.", "2025-07-17"));
        comments.add(createComment(productMap, userCache, "Cargador Inalámbrico", "Patricia López", "Carga rápido pero requiere posicionamiento preciso.", "2025-07-19"));
        comments.add(createComment(productMap, userCache, "HDD Externo", "Gonzalo Espinoza", "Mucho espacio; resistente y confiable.", "2025-07-21"));
        comments.add(createComment(productMap, userCache, "Micrófono", "Elena Herrera", "Calidad de sonido profesional; ideal para podcast.", "2025-07-23"));
        comments.add(createComment(productMap, userCache, "Altavoz Inteligente", "Diego Soto", "Responde bien a comandos de voz; útil en casa.", "2025-07-25"));
        comments.add(createComment(productMap, userCache, "Antena Wi-Fi", "Miguel Rojas", "Amplifica bien la señal pero el rango es limitado.", "2025-07-27"));
        comments.add(createComment(productMap, userCache, "Climatizador", "Estefanía Carrillo", "Enfría rápido pero es algo ruidoso.", "2025-07-29"));
        comments.add(createComment(productMap, userCache, "Raspberry Pi", "Manuel Vargas", "Perfecto para proyectos electrónicos y programación.", "2025-07-31"));
        comments.add(createComment(productMap, userCache, "Capturadora", "Luisa Mejía", "Ideal para streaming y grabaciones en alta calidad.", "2025-08-02"));
        comments.add(createComment(productMap, userCache, "Smart Plug", "Victoria Torres", "Muy práctico; fácil de conectar y configurar.", "2025-08-04"));
        comments.add(createComment(productMap, userCache, "Timbre Inteligente", "Federico Montoya", "Buena cámara; útil para seguridad.", "2025-08-06"));

        comentariosRepository.saveAll(comments);
    }
    
   
    private Comentarios createComment(Map<String, Producto> productMap, Map<String, Usuario> userCache, 
                                     String productName, String userName, String commentText, String date) {
        
        Comentarios c = new Comentarios();
        
        c.setProducto(productMap.get(productName));
        
        Usuario user = userCache.computeIfAbsent(userName, name -> {
            Usuario newUser = new Usuario();
            newUser.setNombre(name);
            newUser.setCorreoElectronico(name.toLowerCase().replace(" ", ".") + "@generico.com");
            newUser.setContraseña(passwordEncoder.encode("password")); 
            newUser.setDireccion("Dirección Genérica");
            newUser.setMetodoDePago("Método Genérico");
            usuarioRepository.save(newUser); 
            System.out.println("  > Usuario generado: " + name);
            return newUser;
        });
        c.setUsuario(user);

        c.setComentario(commentText);
        try {
            c.setFecha(LocalDate.parse(date));
        } catch (Exception e) {
            System.err.println("Error al parsear la fecha " + date + ". Usando fecha actual como fallback.");
            c.setFecha(LocalDate.now());
        }
        
        return c;
    }
}
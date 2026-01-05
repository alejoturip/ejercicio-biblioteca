package com.proyecto.bibliotecapi.model;

import lombok.Data; // Importamos la magia de Lombok
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data // <-- ESTO crea automáticamente todos los Getters, Setters y toString
@NoArgsConstructor // <-- ESTO crea el constructor vacío automáticamente
@AllArgsConstructor // <-- ESTO crea el constructor con todos los datos
public class Libro {
    private Long id;
    private String isbn;
    private String titulo;
    private String autor;
    private Integer anioPublicacion;
    private Boolean disponible;
}
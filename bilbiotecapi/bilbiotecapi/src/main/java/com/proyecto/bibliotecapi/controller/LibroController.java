package com.proyecto.bibliotecapi.controller;

import com.proyecto.bibliotecapi.model.Libro;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/libros")
public class LibroController {

    // Lista en memoria para guardar los libros (Base de datos temporal)
    private List<Libro> listaLibros = new ArrayList<>();
    private Long idContador = 1L;

    @GetMapping
    public ResponseEntity<List<Libro>> obtenerTodos() {
        return new ResponseEntity<>(listaLibros, HttpStatus.OK);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerPorId(@PathVariable Long id) {
        Optional<Libro> libro = listaLibros.stream()
                .filter(l -> l.getId().equals(id))
                .findFirst();

        if (libro.isPresent()) {
            return new ResponseEntity<>(libro.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Libro>> buscarLibros(
            @RequestParam String autor,
            @RequestParam(required = false) Integer anio
    ) {
        List<Libro> filtrados = listaLibros.stream()
                .filter(l -> l.getAutor().equalsIgnoreCase(autor)) // Filtro por autor
                .filter(l -> anio == null || l.getAnioPublicacion().equals(anio)) // Filtro por año (si existe)
                .collect(Collectors.toList());

        return new ResponseEntity<>(filtrados, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Libro> crearLibro(@RequestBody Libro libro) {
        libro.setId(idContador++); // Asignamos ID automático
        listaLibros.add(libro);
        return new ResponseEntity<>(libro, HttpStatus.CREATED); // 201 Created
    }
}
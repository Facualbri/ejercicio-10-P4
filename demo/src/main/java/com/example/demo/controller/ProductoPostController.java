package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Producto;
import com.example.demo.repository.ProductoRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/productos")
@RequiredArgsConstructor
public class ProductoPostController {

    private final ProductoRepository productoRepository;

    @PostMapping
    public Producto guardar(@RequestBody Producto producto) {
        return productoRepository.save(producto);
    }
}

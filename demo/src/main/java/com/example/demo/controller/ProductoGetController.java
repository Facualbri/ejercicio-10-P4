package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Producto;
import com.example.demo.repository.ProductoRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/productos")
@RequiredArgsConstructor
public class ProductoGetController {

    private final ProductoRepository productoRepository;

    @GetMapping
    public Iterable<Producto> listar() {
        return productoRepository.findAll();
    }
}

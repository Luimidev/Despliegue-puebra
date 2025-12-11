package com.Integrador.BACKEND_SPRING.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.Integrador.BACKEND_SPRING.service.CompraService;
import com.Integrador.BACKEND_SPRING.model.Boleta;

import com.Integrador.BACKEND_SPRING.dto.CompraRequestDTO;



@RestController
@RequestMapping("/api/compra")
public class CompraController {

    @Autowired
    CompraService compraService;

    @PostMapping("/{idUsuario}")
public ResponseEntity<Boleta> comprar(
        @PathVariable Long idUsuario,
        @RequestBody CompraRequestDTO request) {

    return ResponseEntity.ok(
            compraService.comprar(idUsuario, request.getDetalles(), request.getMedioPago())
    );
}
}


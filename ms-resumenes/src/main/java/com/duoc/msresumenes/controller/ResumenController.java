package com.duoc.msresumenes.controller;

import java.util.List;
import java.util.Map;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.duoc.msresumenes.dto.ResumenResponse;
import com.duoc.msresumenes.security.UsuarioActual;
import com.duoc.msresumenes.service.ResumenService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/resumenes")
@RequiredArgsConstructor
public class ResumenController {

    private final ResumenService resumenService;

    @GetMapping("/salud")
    public Map<String, Object> salud() {
        return Map.of("estado", "OK", "servicio", "ms-resumenes");
    }
    

    @GetMapping
    @PreAuthorize("hasAnyRole('CLIENTE', 'ADMIN')")
    public List<ResumenResponse> listar(@AuthenticationPrincipal Jwt jwt) {
        return resumenService.listar(UsuarioActual.desde(jwt));
    }

    @GetMapping("/{numero}")
    @PreAuthorize("hasAnyRole('CLIENTE', 'ADMIN')")
    public ResumenResponse obtener(@PathVariable("numero") Long numero,
                                   @AuthenticationPrincipal Jwt jwt) {
        return resumenService.obtener(numero, UsuarioActual.desde(jwt));
    }
}
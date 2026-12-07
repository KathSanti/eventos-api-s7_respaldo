package com.duoc.msresumenes;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import com.duoc.msresumenes.dto.BoletaMensaje;
import com.duoc.msresumenes.exception.ApiException;
import com.duoc.msresumenes.model.ResumenCompra;
import com.duoc.msresumenes.repository.ResumenCompraRepository;
import com.duoc.msresumenes.security.UsuarioActual;
import com.duoc.msresumenes.service.ResumenService;

@ExtendWith(MockitoExtension.class)
class ResumenServiceTest {

    private static final UsuarioActual ANA = new UsuarioActual("oid-ana", List.of("CLIENTE"));
    private static final UsuarioActual LUIS = new UsuarioActual("oid-luis", List.of("CLIENTE"));
    private static final UsuarioActual ADMIN = new UsuarioActual("oid-admin", List.of("ADMIN"));

    @Mock
    private ResumenCompraRepository resumenRepository;

    @InjectMocks
    private ResumenService resumenService;

    @Test
    void guardaLaBoletaQueLlegaDeLaCola() {
        when(resumenRepository.existsByNumeroResumen(1L)).thenReturn(false);
        resumenService.guardar(boleta(1L, "oid-ana"));
        verify(resumenRepository).save(argThat(r ->
                r.getNumeroResumen() == 1L && "oid-ana".equals(r.getUsuarioId()) && r.getFechaRegistro() != null));
    }

    @Test
    void noGuardaDosVecesLaMismaBoleta() {
        when(resumenRepository.existsByNumeroResumen(1L)).thenReturn(true);
        resumenService.guardar(boleta(1L, "oid-ana"));
        verify(resumenRepository, never()).save(any());
    }

    @Test
    void elClienteSoloVeSusResumenes() {
        when(resumenRepository.findByUsuarioId("oid-ana")).thenReturn(List.of(resumen(1L, "oid-ana")));
        assertThat(resumenService.listar(ANA)).hasSize(1);
        verify(resumenRepository, never()).findAll();
    }

    @Test
    void elAdminVeTodos() {
        when(resumenRepository.findAll()).thenReturn(List.of(resumen(1L, "oid-ana"), resumen(2L, "oid-luis")));
        assertThat(resumenService.listar(ADMIN)).hasSize(2);
    }

    @Test
    void otroClienteNoPuedeVerUnResumenAjeno() {
        when(resumenRepository.findByNumeroResumen(7L)).thenReturn(Optional.of(resumen(7L, "oid-ana")));
        assertThatThrownBy(() -> resumenService.obtener(7L, LUIS))
                .isInstanceOf(ApiException.class)
                .hasFieldOrPropertyWithValue("status", HttpStatus.FORBIDDEN);
    }

    @Test
    void resumenInexistenteResponde404() {
        when(resumenRepository.findByNumeroResumen(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> resumenService.obtener(99L, ADMIN))
                .isInstanceOf(ApiException.class)
                .hasFieldOrPropertyWithValue("status", HttpStatus.NOT_FOUND);
    }

    private BoletaMensaje boleta(Long numero, String usuarioId) {
        return new BoletaMensaje(numero, usuarioId, "Ana Pérez", "ana@correo.cl", "Rock Fest",
                LocalDate.now().plusDays(10), 2, new BigDecimal("12500"), new BigDecimal("25000"),
                LocalDateTime.now());
    }

    private ResumenCompra resumen(Long numero, String usuarioId) {
        ResumenCompra r = new ResumenCompra();
        r.setNumeroResumen(numero);
        r.setUsuarioId(usuarioId);
        r.setNombreCliente("Ana Pérez");
        r.setEmailCliente("ana@correo.cl");
        r.setNombreEvento("Rock Fest");
        r.setFechaEvento(LocalDate.now().plusDays(10));
        r.setCantidad(2);
        r.setPrecioUnitario(new BigDecimal("12500"));
        r.setPrecioTotal(new BigDecimal("25000"));
        r.setFechaCompra(LocalDateTime.now());
        r.setFechaRegistro(LocalDateTime.now());
        return r;
    }
}
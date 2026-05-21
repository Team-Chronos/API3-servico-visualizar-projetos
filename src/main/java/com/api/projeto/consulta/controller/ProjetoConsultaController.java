package com.api.projeto.consulta.controller;

import com.api.projeto.consulta.dto.response.ProjetoResponse;
import com.api.projeto.consulta.dto.response.ProjetoUsuarioResponse;
import com.api.projeto.consulta.service.ProjetoConsultaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/projetos")
@RequiredArgsConstructor
public class ProjetoConsultaController {

    private final ProjetoConsultaService projetoConsultaService;

    @GetMapping
    public ResponseEntity<List<ProjetoResponse>> listarTodos() {
        return ResponseEntity.ok(projetoConsultaService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjetoResponse> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(projetoConsultaService.buscarPorId(id));
    }

    @GetMapping("/{id}/usuarios")
    public ResponseEntity<List<ProjetoUsuarioResponse>> listarUsuarios(@PathVariable Integer id) {
        return ResponseEntity.ok(projetoConsultaService.listarUsuarios(id));
    }
}

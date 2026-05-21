package com.api.projeto.consulta.service;

import com.api.projeto.consulta.dto.response.ProjetoResponse;
import com.api.projeto.consulta.dto.response.ProjetoUsuarioResponse;
import java.util.List;

public interface ProjetoConsultaService {
    List<ProjetoResponse> listarTodos();
    ProjetoResponse buscarPorId(Integer id);
    List<ProjetoUsuarioResponse> listarUsuarios(Integer projetoId);
}

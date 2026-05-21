package com.api.projeto.consulta.service;

import com.api.projeto.consulta.dto.response.ProjetoResponse;
import com.api.projeto.consulta.dto.response.ProjetoUsuarioResponse;
import com.api.projeto.consulta.entity.Projeto;
import com.api.projeto.consulta.entity.TipoProjeto;
import com.api.projeto.consulta.exception.RecursoNaoEncontradoException;
import com.api.projeto.consulta.repository.ProjetoRepository;
import com.api.projeto.consulta.repository.ProjetoUsuarioRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProjetoConsultaServiceImpl implements ProjetoConsultaService {

    private final ProjetoRepository projetoRepository;
    private final ProjetoUsuarioRepository projetoUsuarioRepository;

    public ProjetoConsultaServiceImpl(ProjetoRepository projetoRepository,
            ProjetoUsuarioRepository projetoUsuarioRepository) {
        this.projetoRepository = projetoRepository;
        this.projetoUsuarioRepository = projetoUsuarioRepository;
    }

    @Override
    @Cacheable(value = "projetos")
    public List<ProjetoResponse> listarTodos() {
        return projetoRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    @Cacheable(value = "projeto", key = "#id")
    public ProjetoResponse buscarPorId(Integer id) {
        return toResponse(buscarOuLancar(id));
    }

    @Override
    @Cacheable(value = "projeto-usuarios", key = "#projetoId")
    public List<ProjetoUsuarioResponse> listarUsuarios(Integer projetoId) {
        buscarOuLancar(projetoId);
        return projetoUsuarioRepository.findByIdProjetoId(projetoId)
                .stream().map(pu -> new ProjetoUsuarioResponse(
                        pu.getId().getProjetoId(),
                        pu.getId().getUsuarioId(),
                        pu.getValorHora()))
                .toList();
    }

    private Projeto buscarOuLancar(Integer id) {
        return projetoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Projeto não encontrado: id=" + id));
    }

    private ProjetoResponse toResponse(Projeto p) {
        BigDecimal valorTotal = null;
        if (p.getTipoProjeto() == TipoProjeto.HORA_FECHADA && p.getHorasContratadas() != null) {
            valorTotal = p.getValorHoraBase()
                    .multiply(p.getHorasContratadas())
                    .setScale(2, java.math.RoundingMode.HALF_UP);
        }
        return new ProjetoResponse(
                p.getId(), p.getNome(), p.getCodigo(), p.getTipoProjeto(),
                p.getValorHoraBase(), p.getHorasContratadas(), valorTotal,
                p.getDataInicio(), p.getDataFim(), p.getResponsavelId());
    }
}

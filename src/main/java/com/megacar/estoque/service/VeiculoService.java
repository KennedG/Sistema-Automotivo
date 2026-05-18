package com.megacar.estoque.service;

import java.math.BigDecimal;
import java.time.Year;
import java.util.List;

import org.springframework.stereotype.Service;

import com.megacar.estoque.model.Modelo;
import com.megacar.estoque.model.StatusVeiculo;
import com.megacar.estoque.model.Veiculo;
import com.megacar.estoque.repository.VeiculoRepository;

@Service
public class VeiculoService {

    private final VeiculoRepository repository;
    private final MarcaService marcaService;
    private final ModeloService modeloService;

    public VeiculoService(
            VeiculoRepository repository,
            MarcaService marcaService,
            ModeloService modeloService) {
        this.repository = repository;
        this.marcaService = marcaService;
        this.modeloService = modeloService;
    }

    public List<Veiculo> listar(
            Long marcaId,
            Long modeloId,
            Integer ano,
            BigDecimal precoMin,
            BigDecimal precoMax,
            StatusVeiculo status) {
        return repository.findAll(VeiculoRepository.filtrar(
                marcaId, modeloId, ano, precoMin, precoMax, status));
    }

    public Veiculo buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Veiculo nao encontrado."));
    }

    public Veiculo salvar(Veiculo veiculo) {
        validar(veiculo);
        veiculo.setMarca(marcaService.buscarPorId(veiculo.getMarca().getId()));
        Modelo modelo = modeloService.buscarPorId(veiculo.getModelo().getId());
        if (!modelo.getMarca().getId().equals(veiculo.getMarca().getId())) {
            throw new RegraNegocioException("O modelo informado nao pertence a marca selecionada.");
        }
        veiculo.setModelo(modelo);
        return repository.save(veiculo);
    }

    public Veiculo atualizar(Long id, Veiculo veiculo) {
        Veiculo atual = buscarPorId(id);
        atual.setMarca(veiculo.getMarca());
        atual.setModelo(veiculo.getModelo());
        atual.setAnoFabricacao(veiculo.getAnoFabricacao());
        atual.setCor(veiculo.getCor());
        atual.setPreco(veiculo.getPreco());
        atual.setQuilometragem(veiculo.getQuilometragem());
        atual.setStatus(veiculo.getStatus());
        return salvar(atual);
    }

    public void remover(Long id) {
        repository.delete(buscarPorId(id));
    }

    private void validar(Veiculo veiculo) {
        if (veiculo.getMarca() == null || veiculo.getMarca().getId() == null) {
            throw new RegraNegocioException("A marca do veiculo e obrigatoria.");
        }
        if (veiculo.getModelo() == null || veiculo.getModelo().getId() == null) {
            throw new RegraNegocioException("O modelo do veiculo e obrigatorio.");
        }
        if (veiculo.getAnoFabricacao() == null || veiculo.getAnoFabricacao() < 1900
                || veiculo.getAnoFabricacao() > Year.now().getValue() + 1) {
            throw new RegraNegocioException("Ano de fabricacao invalido.");
        }
        if (veiculo.getCor() == null || veiculo.getCor().trim().isEmpty()) {
            throw new RegraNegocioException("A cor do veiculo e obrigatoria.");
        }
        if (veiculo.getPreco() == null || veiculo.getPreco().compareTo(BigDecimal.ZERO) < 0) {
            throw new RegraNegocioException("O preco nao pode ser negativo.");
        }
        if (veiculo.getQuilometragem() == null || veiculo.getQuilometragem() < 0) {
            throw new RegraNegocioException("A quilometragem nao pode ser negativa.");
        }
        if (veiculo.getStatus() == null) {
            throw new RegraNegocioException("O status do veiculo e obrigatorio.");
        }
    }
}

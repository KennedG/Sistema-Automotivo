package com.megacar.estoque.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.megacar.estoque.model.Modelo;
import com.megacar.estoque.repository.ModeloRepository;

@Service
public class ModeloService {

    private final ModeloRepository repository;
    private final MarcaService marcaService;

    public ModeloService(ModeloRepository repository, MarcaService marcaService) {
        this.repository = repository;
        this.marcaService = marcaService;
    }

    public List<Modelo> listar(Long marcaId) {
        if (marcaId != null) {
            return repository.findByMarcaId(marcaId);
        }
        return repository.findAll();
    }

    public Modelo buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Modelo nao encontrado."));
    }

    public Modelo salvar(Modelo modelo) {
        validar(modelo);
        modelo.setMarca(marcaService.buscarPorId(modelo.getMarca().getId()));
        return repository.save(modelo);
    }

    public Modelo atualizar(Long id, Modelo modelo) {
        Modelo atual = buscarPorId(id);
        atual.setNome(modelo.getNome());
        atual.setMarca(modelo.getMarca());
        return salvar(atual);
    }

    public void remover(Long id) {
        repository.delete(buscarPorId(id));
    }

    private void validar(Modelo modelo) {
        if (modelo.getNome() == null || modelo.getNome().trim().isEmpty()) {
            throw new RegraNegocioException("O nome do modelo e obrigatorio.");
        }
        if (modelo.getMarca() == null || modelo.getMarca().getId() == null) {
            throw new RegraNegocioException("A marca do modelo e obrigatoria.");
        }
    }
}

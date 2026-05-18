package com.megacar.estoque.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.megacar.estoque.model.Marca;
import com.megacar.estoque.repository.MarcaRepository;

@Service
public class MarcaService {

    private final MarcaRepository repository;

    public MarcaService(MarcaRepository repository) {
        this.repository = repository;
    }

    public List<Marca> listar() {
        return repository.findAll();
    }

    public Marca buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Marca nao encontrada."));
    }

    public Marca salvar(Marca marca) {
        validarNome(marca.getNome());
        repository.findByNomeIgnoreCase(marca.getNome()).ifPresent(existente -> {
            if (!existente.getId().equals(marca.getId())) {
                throw new RegraNegocioException("Ja existe uma marca com esse nome.");
            }
        });
        return repository.save(marca);
    }

    public Marca atualizar(Long id, Marca marca) {
        Marca atual = buscarPorId(id);
        atual.setNome(marca.getNome());
        return salvar(atual);
    }

    public void remover(Long id) {
        repository.delete(buscarPorId(id));
    }

    private void validarNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new RegraNegocioException("O nome da marca e obrigatorio.");
        }
    }
}

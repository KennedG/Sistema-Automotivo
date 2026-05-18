package com.megacar.estoque;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.megacar.estoque.model.Marca;
import com.megacar.estoque.model.Modelo;
import com.megacar.estoque.model.StatusVeiculo;
import com.megacar.estoque.model.Veiculo;
import com.megacar.estoque.repository.MarcaRepository;
import com.megacar.estoque.repository.ModeloRepository;
import com.megacar.estoque.repository.VeiculoRepository;

@Component
public class DataLoader implements CommandLineRunner {

    private final MarcaRepository marcaRepository;
    private final ModeloRepository modeloRepository;
    private final VeiculoRepository veiculoRepository;

    public DataLoader(
            MarcaRepository marcaRepository,
            ModeloRepository modeloRepository,
            VeiculoRepository veiculoRepository) {
        this.marcaRepository = marcaRepository;
        this.modeloRepository = modeloRepository;
        this.veiculoRepository = veiculoRepository;
    }

    @Override
    public void run(String... args) {
        if (marcaRepository.count() > 0) {
            return;
        }

        Marca toyota = marcaRepository.save(new Marca("Toyota"));
        Marca honda = marcaRepository.save(new Marca("Honda"));

        Modelo corolla = modeloRepository.save(new Modelo("Corolla", toyota));
        Modelo civic = modeloRepository.save(new Modelo("Civic", honda));

        veiculoRepository.save(criarVeiculo(toyota, corolla, 2022, "Prata", "128900.00", 32000, StatusVeiculo.DISPONIVEL));
        veiculoRepository.save(criarVeiculo(honda, civic, 2021, "Preto", "119500.00", 41000, StatusVeiculo.RESERVADO));
    }

    private Veiculo criarVeiculo(
            Marca marca,
            Modelo modelo,
            Integer ano,
            String cor,
            String preco,
            Integer quilometragem,
            StatusVeiculo status) {
        Veiculo veiculo = new Veiculo();
        veiculo.setMarca(marca);
        veiculo.setModelo(modelo);
        veiculo.setAnoFabricacao(ano);
        veiculo.setCor(cor);
        veiculo.setPreco(new BigDecimal(preco));
        veiculo.setQuilometragem(quilometragem);
        veiculo.setStatus(status);
        return veiculo;
    }
}

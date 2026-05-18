package com.megacar.estoque.repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.Predicate;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.megacar.estoque.model.StatusVeiculo;
import com.megacar.estoque.model.Veiculo;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long>, JpaSpecificationExecutor<Veiculo> {

    static Specification<Veiculo> filtrar(
            Long marcaId,
            Long modeloId,
            Integer ano,
            BigDecimal precoMin,
            BigDecimal precoMax,
            StatusVeiculo status) {
        return (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (marcaId != null) {
                predicates.add(builder.equal(root.get("marca").get("id"), marcaId));
            }
            if (modeloId != null) {
                predicates.add(builder.equal(root.get("modelo").get("id"), modeloId));
            }
            if (ano != null) {
                predicates.add(builder.equal(root.get("anoFabricacao"), ano));
            }
            if (precoMin != null) {
                predicates.add(builder.greaterThanOrEqualTo(root.get("preco"), precoMin));
            }
            if (precoMax != null) {
                predicates.add(builder.lessThanOrEqualTo(root.get("preco"), precoMax));
            }
            if (status != null) {
                predicates.add(builder.equal(root.get("status"), status));
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}

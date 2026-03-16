package br.com.fecaf.repository;

import br.com.fecaf.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VeiculoRepository extends JpaRepository<Veiculo, Integer> {

    List<Veiculo> findByMarca(String marca);

    List<Veiculo> findByModelo(String modelo);

    List<Veiculo> findByAno(int ano);

    List<Veiculo> findByStatus(String status);

    List<Veiculo> findByPrecoLessThanEqual(double preco);

}
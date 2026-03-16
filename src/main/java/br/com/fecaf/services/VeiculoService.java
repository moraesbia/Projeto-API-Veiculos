package br.com.fecaf.services;

import br.com.fecaf.model.Veiculo;
import br.com.fecaf.repository.VeiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VeiculoService {

    @Autowired
    private VeiculoRepository veiculoRepository;

    public List<Veiculo> listarVeiculos() {
        return veiculoRepository.findAll();
    }

    public Veiculo salvarVeiculo(Veiculo veiculo) {
        return veiculoRepository.save(veiculo);
    }

    public void deletarVeiculo(int id) {
        veiculoRepository.deleteById(id);
    }

    public Veiculo atualizarVeiculo(Integer id, Veiculo veiculo) {

        Optional<Veiculo> veiculoExistente = veiculoRepository.findById(id);

        if (veiculoExistente.isPresent()) {

            Veiculo veiculoAtualizado = veiculoExistente.get();

            veiculoAtualizado.setMarca(veiculo.getMarca());
            veiculoAtualizado.setModelo(veiculo.getModelo());
            veiculoAtualizado.setAno(veiculo.getAno());
            veiculoAtualizado.setCor(veiculo.getCor());
            veiculoAtualizado.setPreco(veiculo.getPreco());
            veiculoAtualizado.setQuilometragem(veiculo.getQuilometragem());
            veiculoAtualizado.setStatus(veiculo.getStatus());

            return veiculoRepository.save(veiculoAtualizado);

        } else {
            return null;
        }
    }

    public List<Veiculo> buscarPorMarca(String marca){
        return veiculoRepository.findByMarca(marca);
    }

    public List<Veiculo> buscarPorModelo(String modelo){
        return veiculoRepository.findByModelo(modelo);
    }

    public List<Veiculo> buscarPorAno(int ano){
        return veiculoRepository.findByAno(ano);
    }

    public List<Veiculo> buscarPorStatus(String status){
        return veiculoRepository.findByStatus(status);
    }

    public List<Veiculo> buscarPorPreco(double preco){
        return veiculoRepository.findByPrecoLessThanEqual(preco);
    }

}
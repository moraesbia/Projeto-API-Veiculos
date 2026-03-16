package br.com.fecaf.controller;

import br.com.fecaf.model.Veiculo;
import br.com.fecaf.services.VeiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/veiculos")
@CrossOrigin(origins = "*")
public class VeiculoController {

    @Autowired
    private VeiculoService veiculoService;

    @GetMapping("/listarVeiculos")
    public List<Veiculo> listarVeiculos() {
        return veiculoService.listarVeiculos();
    }

    @PostMapping("/cadastrarVeiculo")
    public ResponseEntity<Veiculo> salvarVeiculo(@RequestBody Veiculo veiculo) {

        Veiculo novoVeiculo = veiculoService.salvarVeiculo(veiculo);

        return ResponseEntity.status(HttpStatus.CREATED).body(novoVeiculo);
    }

    @DeleteMapping("/deletarVeiculo/{id}")
    public ResponseEntity<Void> deletarVeiculo(@PathVariable int id) {

        veiculoService.deletarVeiculo(id);

        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }

    @PutMapping("/atualizarVeiculo/{id}")
    public ResponseEntity<Veiculo> atualizarVeiculo(@PathVariable Integer id,
                                                    @RequestBody Veiculo veiculo) {

        Veiculo veiculoAtualizado = veiculoService.atualizarVeiculo(id, veiculo);

        if (veiculoAtualizado != null) {
            return ResponseEntity.ok(veiculoAtualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/buscarPorMarca/{marca}")
    public List<Veiculo> buscarPorMarca(@PathVariable String marca){
        return veiculoService.buscarPorMarca(marca);
    }

    @GetMapping("/buscarPorModelo/{modelo}")
    public List<Veiculo> buscarPorModelo(@PathVariable String modelo){
        return veiculoService.buscarPorModelo(modelo);
    }

    @GetMapping("/buscarPorAno/{ano}")
    public List<Veiculo> buscarPorAno(@PathVariable int ano){
        return veiculoService.buscarPorAno(ano);
    }

    @GetMapping("/buscarPorStatus/{status}")
    public List<Veiculo> buscarPorStatus(@PathVariable String status){
        return veiculoService.buscarPorStatus(status);
    }

    @GetMapping("/buscarPorPreco/{preco}")
    public List<Veiculo> buscarPorPreco(@PathVariable double preco){
        return veiculoService.buscarPorPreco(preco);
    }


}
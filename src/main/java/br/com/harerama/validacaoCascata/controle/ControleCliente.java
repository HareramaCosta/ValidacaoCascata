package br.com.harerama.validacaoCascata.controle;

import br.com.harerama.validacaoCascata.modelo.Cliente;
import br.com.harerama.validacaoCascata.servico.ServicoCliente;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/clientes")
public class ControleCliente {

    private ServicoCliente servicoCliente;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    private ResponseEntity<Cliente> salvar(@RequestBody @Valid Cliente cliente) {
        return ResponseEntity.ok(servicoCliente.salvar(cliente));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> capturar(Exception e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }

}

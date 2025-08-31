package br.com.harerama.validacaoCascata.controle;

import br.com.harerama.validacaoCascata.modelo.Telefone;
import br.com.harerama.validacaoCascata.servico.ServicoTelefone;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/telefones")
public class ControleTelefone {

    private ServicoTelefone servicoTelefone;

    @GetMapping
    private ResponseEntity<List<Telefone>> listar() {
        return ResponseEntity.ok(Collections.emptyList());
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    private ResponseEntity<Telefone> salvar(@RequestBody @Valid Telefone telefone) {
        return ResponseEntity.ok(servicoTelefone.salvar(telefone));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> capturar(Exception e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }

}

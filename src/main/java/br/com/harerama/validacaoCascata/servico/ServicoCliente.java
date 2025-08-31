package br.com.harerama.validacaoCascata.servico;

import br.com.harerama.validacaoCascata.modelo.Cliente;
import br.com.harerama.validacaoCascata.repositorio.RepositorioCliente;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@AllArgsConstructor
@Service
public class ServicoCliente {

    private RepositorioCliente repositorioCliente;

    @Transactional
    public Cliente salvar(Cliente cliente) {
        return repositorioCliente.save(cliente);
    }

}

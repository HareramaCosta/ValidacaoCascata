package br.com.harerama.validacaoCascata.servico;


import br.com.harerama.validacaoCascata.modelo.Telefone;
import br.com.harerama.validacaoCascata.repositorio.RepositorioTelefone;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@AllArgsConstructor
@Service
public class ServicoTelefone {

    private RepositorioTelefone repositorioTelefone;

    @Transactional
    public Telefone salvar(Telefone telefone) {
        return repositorioTelefone.save(telefone);
    }

}

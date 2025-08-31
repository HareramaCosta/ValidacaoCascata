package br.com.harerama.validacaoCascata.repositorio;

import br.com.harerama.validacaoCascata.modelo.Telefone;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioTelefone extends JpaRepository<Telefone, Long> {
}

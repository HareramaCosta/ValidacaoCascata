package br.com.harerama.validacaoCascata.repositorio;

import br.com.harerama.validacaoCascata.modelo.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositorioCliente extends JpaRepository<Cliente, Long> {
}

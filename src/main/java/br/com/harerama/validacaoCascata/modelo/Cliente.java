package br.com.harerama.validacaoCascata.modelo;

import br.com.harerama.validacaoCascata.validacao.GrupoValidacao;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.groups.Default;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
public class Cliente {

    @NotNull(groups = GrupoValidacao.IdCliente.class)
    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(groups = Default.class)
    @Size(max = 100)
    private String nome;

    @NotBlank
    @Size(max = 100)
    private String sobrenome;

    @OneToMany(mappedBy = "cliente")
    private List<Telefone> telefones;

}

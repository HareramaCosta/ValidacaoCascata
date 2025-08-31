package br.com.harerama.validacaoCascata.modelo;

import br.com.harerama.validacaoCascata.validacao.GrupoValidacao;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.groups.ConvertGroup;
import jakarta.validation.groups.Default;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
public class Telefone {

    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 20)
    private String numero;

    @NotBlank
    @Size(max = 20)
    private String tipo;

    @Valid
    @ConvertGroup(to = GrupoValidacao.IdCliente.class)
    @NotNull
    @ManyToOne
    private Cliente cliente;

}

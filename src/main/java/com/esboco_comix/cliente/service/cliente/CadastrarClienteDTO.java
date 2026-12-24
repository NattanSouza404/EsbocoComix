package com.esboco_comix.cliente.service.cliente;

import java.time.LocalDate;
import java.util.List;

import com.esboco_comix.cliente.dominio.enuns.Genero;
import com.esboco_comix.cliente.dominio.value_objects.Telefone;
import com.esboco_comix.cliente.service.cartaocredito.CadastrarCartaoCreditoDTO;
import com.esboco_comix.cliente.service.endereco.CadastrarEnderecoDTO;

import lombok.Builder;

@Builder
public record CadastrarClienteDTO(
    String  nome,
    Genero  genero,
    LocalDate dataNascimento,
    String cpf,
    String email,

    Telefone telefone,

    List<CadastrarEnderecoDTO> enderecos,
    List<CadastrarCartaoCreditoDTO> cartoesCredito,

    String senhaNova,
    String senhaConfirmacao
){}

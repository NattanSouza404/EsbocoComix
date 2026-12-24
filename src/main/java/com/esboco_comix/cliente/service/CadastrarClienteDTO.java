package com.esboco_comix.cliente.service;

import java.time.LocalDate;
import java.util.List;

import com.esboco_comix.cliente.cartao.service.CadastrarCartaoCreditoDTO;
import com.esboco_comix.cliente.dominio.Genero;
import com.esboco_comix.cliente.dominio.Telefone;
import com.esboco_comix.cliente.endereco.service.CadastrarEnderecoDTO;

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

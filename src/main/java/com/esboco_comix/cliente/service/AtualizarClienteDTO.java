package com.esboco_comix.cliente.service;

import com.esboco_comix.cliente.dominio.Telefone;

public record AtualizarClienteDTO(
    int id,
    String nome,
    String genero,
    String dataNascimento,
    String cpf,
    String email,
    Telefone telefone
) {}
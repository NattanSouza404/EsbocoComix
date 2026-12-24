package com.esboco_comix.webapp.base.factories;

import java.time.LocalDate;

import com.esboco_comix.cliente.dominio.Cliente;
import com.esboco_comix.cliente.dominio.Cpf;
import com.esboco_comix.cliente.dominio.Email;
import com.esboco_comix.cliente.dominio.Genero;
import com.esboco_comix.cliente.dominio.Telefone;
import com.esboco_comix.cliente.dominio.TipoTelefone;

public class ClienteTesteFactory {

    public static Cliente criar(){
        return Cliente.builder()
            .nome("Humberto Neves")
            .cpf(new Cpf("11122233344"))
            .email(new Email("humberto@email.com"))
            .dataNascimento(LocalDate.of(2013, 2, 3))
            .genero(Genero.MASCULINO)

            .telefone(
                new Telefone("11", "99999999", TipoTelefone.CELULAR)
            )
        .build();
    }
}

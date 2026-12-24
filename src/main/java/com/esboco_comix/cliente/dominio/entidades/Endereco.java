package com.esboco_comix.cliente.dominio.entidades;

import com.esboco_comix.cliente.dominio.enuns.TipoLogradouro;
import com.esboco_comix.cliente.dominio.enuns.TipoResidencial;
import com.esboco_comix.cliente.dominio.value_objects.Cep;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Builder;
import lombok.Getter;

@Getter
public class Endereco {
    private int id;
    private String fraseCurta;
    private String logradouro;
    private TipoLogradouro tipoLogradouro;
    private TipoResidencial tipoResidencial;
    private String numero;
    private String bairro;
    private Cep cep;
    private String cidade;
    private String estado;
    private String pais;

    @JsonProperty("isResidencial")
    private Boolean isResidencial;

    @JsonProperty("isEntrega")
    private Boolean isEntrega;

    @JsonProperty("isCobranca")
    private Boolean isCobranca;

    private String observacoes;

    @JsonProperty("isAtivo")
    private Boolean isAtivo;

    private int idCliente;

    @Builder
    public Endereco(
        int id,
        String fraseCurta,
        String logradouro,
        TipoLogradouro tipoLogradouro,
        TipoResidencial tipoResidencial,
        String numero,
        String bairro,
        Cep cep,
        String cidade,
        String estado,
        String pais,

        Boolean isResidencial,

        Boolean isEntrega,

        Boolean isCobranca,

        String observacoes,

        Boolean isAtivo,

        int idCliente
    ){
        this.id = id;
        this.fraseCurta = fraseCurta;
        this.logradouro = logradouro;
        this.tipoLogradouro = tipoLogradouro;
        this.tipoResidencial = tipoResidencial;
        this.numero = numero;
        this.bairro = bairro;
        this.cep = cep;
        this.cidade = cidade;
        this.estado = estado;
        this.pais = pais;
        this.isResidencial = isResidencial;
        this.isEntrega = isEntrega;
        this.isCobranca = isCobranca;

        this.observacoes = observacoes;
        this.isAtivo = isAtivo;

        this.idCliente = idCliente;

        this.validar();
    }

    private void validar(){
        if (fraseCurta == null || fraseCurta.isBlank()) {
            throw new IllegalArgumentException("Frase curta do endereço não pode ser nula ou vazia!");
        }

        if (numero == null || numero.isBlank()) {
            throw new IllegalArgumentException("Número do endereço não pode ser nulo ou vazio!");
        }

        if (logradouro == null || logradouro.isBlank()) {
            throw new IllegalArgumentException("Logradouro do endereço não pode ser nulo ou vazio!");
        }

        if (tipoLogradouro == null) {
            throw new IllegalArgumentException("Tipo de logradouro do endereço não pode ser nulo!");
        }

        if (tipoResidencial == null) {
            throw new IllegalArgumentException("Tipo de residência do endereço não pode ser nulo!");
        }

        if (bairro == null || bairro.isBlank()) {
            throw new IllegalArgumentException("Bairro do endereço não pode ser nulo ou vazio!");
        }

        if (cidade == null || cidade.isBlank()) {
            throw new IllegalArgumentException("Cidade do endereço não pode ser nula ou vazia!");
        }

        if (estado == null || estado.isBlank()) {
            throw new IllegalArgumentException("Estado do endereço não pode ser nulo ou vazio!");
        }

        if (pais == null || pais.isBlank()) {
            throw new IllegalArgumentException("País do endereço não pode ser nulo ou vazio!");
        }

        if (isResidencial == null){
            throw new IllegalArgumentException("Obrigatório informar se o endereço é residencial ou não!");
        }

        if (isEntrega == null){
            throw new IllegalArgumentException("Obrigatório informar se o endereço é de entrega ou não!");
        }
        
        if (isCobranca == null){
            throw new IllegalArgumentException("Obrigatório informar se o endereço é de cobrança ou não!");
        }
    }

    public void atualizarIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }
}

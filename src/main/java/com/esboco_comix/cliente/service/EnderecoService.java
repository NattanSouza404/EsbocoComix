package com.esboco_comix.cliente.service;

import java.util.List;

import com.esboco_comix.cliente.dao.EnderecoDAO;
import com.esboco_comix.cliente.dominio.entidades.Endereco;
import com.esboco_comix.cliente.dto.AtualizarEnderecoDTO;
import com.esboco_comix.cliente.dto.CadastrarEnderecoDTO;
import com.esboco_comix.cliente.mapper.EnderecoDTOMapper;

public class EnderecoService {

    private EnderecoDAO enderecoDAO = new EnderecoDAO();

    private EnderecoDTOMapper mapper = new EnderecoDTOMapper();

    public Endereco inserir(CadastrarEnderecoDTO dto) {
        return enderecoDAO.inserir(
            mapper.toEntidade(dto)
        );
    }

    public List<Endereco> consultarByIDCliente(int id)  {
        return enderecoDAO.consultarByIDCliente(id);
    }

    public Endereco atualizar(AtualizarEnderecoDTO dto) {
        Endereco e = mapper.toEntidade(dto);
        return enderecoDAO.atualizar(e);
    }

    public void inativar(Endereco e)  {
        enderecoDAO.inativar(e);
    }

}

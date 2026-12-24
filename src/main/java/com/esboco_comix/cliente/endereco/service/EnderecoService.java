package com.esboco_comix.cliente.endereco.service;

import java.util.List;

import com.esboco_comix.cliente.endereco.dao.EnderecoDAO;
import com.esboco_comix.cliente.endereco.dominio.Endereco;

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

package br.com.hpinheiro.services;

import br.com.hpinheiro.domain.Cliente;
import br.com.hpinheiro.exceptions.DAOException;
import br.com.hpinheiro.services.generic.IGenericService;

public interface IClienteService extends IGenericService<Cliente, Long> {

//	Boolean cadastrar(Cliente cliente) throws TipoChaveNaoEncontradaException;
//
	Cliente buscarPorCPF(Long cpf) throws DAOException;
//
//	void excluir(Long cpf);
//
//	void alterar(Cliente cliente) throws TipoChaveNaoEncontradaException;

}
package br.com.hpinheiro.dao;

import br.com.hpinheiro.dao.generic.IGenericDAO;
import br.com.hpinheiro.domain.Venda;
import br.com.hpinheiro.exceptions.DAOException;
import br.com.hpinheiro.exceptions.TipoChaveNaoEncontradaException;

public interface IVendaDAO extends IGenericDAO<Venda, String> {

	public void finalizarVenda(Venda venda) throws TipoChaveNaoEncontradaException, DAOException;
	
	public void cancelarVenda(Venda venda) throws TipoChaveNaoEncontradaException, DAOException;
}

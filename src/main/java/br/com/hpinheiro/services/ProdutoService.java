package br.com.hpinheiro.services;

import br.com.hpinheiro.dao.IProdutoDAO;
import br.com.hpinheiro.domain.Produto;
import br.com.hpinheiro.services.generic.GenericService;

public class ProdutoService extends GenericService<Produto, String> implements IProdutoService {

	public ProdutoService(IProdutoDAO dao) {
		super(dao);
	}

}
package br.com.rpirez.dao;

import java.sql.SQLException;
import java.util.List;

import br.com.rpirez.domain.Produto;

public interface IProdutoDAO {

	public Integer cadastrar(Produto produto) throws SQLException;

	public Produto consultar(String codigo) throws SQLException;

	public Integer excluir(Produto produtoBD) throws SQLException;

	public List<Produto> buscarTodos() throws SQLException;

	public Integer atualizar(Produto produtoBD) throws SQLException;
}

package model.dao;

import java.util.List;

import model.Estacao;
import model.ModelException;

public interface EstacaoDAO {
	boolean save(Estacao estacao) throws ModelException;
	boolean update(Estacao estacao) throws ModelException;
	boolean delete(Estacao estacao) throws ModelException;
	List<Estacao> listAll() throws ModelException;
	Estacao findById(int id) throws ModelException;
}

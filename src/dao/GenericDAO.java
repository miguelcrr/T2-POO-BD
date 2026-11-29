package dao;

import java.sql.SQLException;
import java.util.List;

public interface GenericDAO<T> {

    void inserir(T obj) throws SQLException;

    void atualizar(T obj) throws SQLException;

    void excluir(int id) throws SQLException;

    T buscarPorId(int id) throws SQLException;

    List<T> listarTodos() throws SQLException;
}

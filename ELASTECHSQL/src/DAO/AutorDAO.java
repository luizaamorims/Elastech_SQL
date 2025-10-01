package DAO;

import java.util.List;

public interface AutorDAO {
    void salvar(Autor autor);
    Autor buscarPorId(int id);
    List<Autor> listarTodos();
    void atualizar(Autor autor);
    void deletarPorId(int id);
}

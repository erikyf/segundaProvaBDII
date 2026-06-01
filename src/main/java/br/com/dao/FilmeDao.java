package br.com.dao;

import br.com.model.Filme;
import java.util.List;

public interface FilmeDao {
    void salvar (Filme filme);
    void atualizar(Filme filme);
    Filme buscarPorId(String id);
    List<Filme> buscarTodos();
    List<Filme> buscarComFiltro(String filtro);
    void excluir(String id);
}

package br.com.service;

import br.com.dao.FilmeDao;
import br.com.model.Filme;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import redis.clients.jedis.Jedis;

import java.util.List;

import static br.com.dao.FilmeDaoFactory.filmeDao;

public class FilmeService {
    private final FilmeDao filmeDao;
    private final Jedis jedis = new Jedis("localhost", 6379);
    private final ObjectMapper objectMapper = new ObjectMapper();

    public FilmeService(FilmeDao filmeDao) {
        this.filmeDao = filmeDao;
    }

    public void salvar(Filme filme) {
        filmeDao.salvar(filme);
    }

    public Filme buscarPorId(String id) throws JsonProcessingException {
        String chave = "filme:" + id;
        String cache = jedis.get(chave);

        if (cache != null) {
            return objectMapper.readValue(cache, Filme.class);
        }

        Filme filme = filmeDao.buscarPorId(id);
        jedis.setex(chave, 120, objectMapper.writeValueAsString(filme));
        return filme;
    }

    public void atualizar(Filme filme) {

        filmeDao.atualizar(filme);
        String chave = "filme:" + filme.getId();
        jedis.del(chave);
    }

    public void excluir(String id) {
        filmeDao.excluir(id);
        String chave = "filme:" + id;
        jedis.del(chave);
    }

    public List<Filme> buscarTodos() {
        return filmeDao.buscarTodos();
    }

    public List<Filme> buscarComFiltro(String filtro) {
        return filmeDao.buscarComFiltro(filtro);
    }

    public List<Filme> buscarComFiltroDeAno(Integer anoLancamento) { return filmeDao.buscarComFiltroDeAno(anoLancamento); }

    public List<Filme> buscarComFiltroDeGenero(String genero) { return filmeDao.buscarComFiltroDeGenero(genero); }

}

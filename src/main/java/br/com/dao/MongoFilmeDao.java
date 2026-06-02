package br.com.dao;

import br.com.model.Filme;
import br.com.model.StatusFilme;
import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;

public class MongoFilmeDao implements FilmeDao {
    private final MongoCollection<Document> filmeCollection;

    public MongoFilmeDao(MongoClient mongoClient) {
        MongoDatabase mongoDatabase = mongoClient.getDatabase("segundaprovaBDII");
        this.filmeCollection = mongoDatabase.getCollection("filmes");
    }

    @Override
    public void salvar(Filme filme) {
        Document document = new Document("titulo", filme.getTitulo())
                .append("diretor", filme.getDiretor())
                .append("genero", filme.getGenero())
                .append("anoLancamento", filme.getAnoLancamento())
                .append("duracaoMinutos", filme.getDuracaoMinutos())
                .append("avaliacao", filme.getAvaliacao())
                .append("status", filme.getStatus());                ;

        filmeCollection.insertOne(document);
    }

    @Override
    public void atualizar(Filme filme) {
        Document document = new Document("titulo", filme.getTitulo())
                .append("diretor", filme.getDiretor())
                .append("genero", filme.getGenero())
                .append("anoLancamento", filme.getAnoLancamento())
                .append("duracaoMinutos", filme.getDuracaoMinutos())
                .append("avaliacao", filme.getAvaliacao())
                .append("status", filme.getStatus());

        filmeCollection.updateOne(Filters.eq("_id", new ObjectId(filme.getId())),
                new Document("$set", document));
    }

    @Override
    public Filme buscarPorId(String id) {
        Document document = filmeCollection.find(Filters.eq("_id", new ObjectId(id))).first();

        return (document != null) ? new Filme(
                document.getObjectId("_id").toString(),
                document.getString("titulo"),
                document.getString("diretor"),
                document.getString("genero"),
                document.getInteger("anoLancamento"),
                document.getInteger("duracaoMinutos"),
                document.getDouble("avaliacao"),
                (StatusFilme) document.get("status")
        ) : null;
    }

    @Override
    public List<Filme> buscarTodos() {
        List<Filme> lista = new ArrayList<>();

        FindIterable <Document> cursor = filmeCollection.find();

        for (Document document : cursor) {
            lista.add( new Filme(document.getObjectId("_id").toString(),
                    document.getString("titulo"),
                    document.getString("diretor"),
                    document.getString("genero"),
                    document.getInteger("anoLancamento"),
                    document.getInteger("duracaoMinutos"),
                    document.getDouble("avaliacao"),
                    (StatusFilme) document.get("status")));
        }
        return lista;
    }

    @Override
    public List<Filme> buscarComFiltro(String filtro) {
        List<Filme> lista = new ArrayList<>();

        FindIterable <Document> cursor = filmeCollection.find(Filters.eq("filtro", filtro));

        for (Document document : cursor) {
            lista.add( new Filme(
                    document.getObjectId("_id").toString(),
                    document.getString("titulo"),
                    document.getString("diretor"),
                    document.getString("genero"),
                    document.getInteger("anoLancamento"),
                    document.getInteger("duracaoMinutos"),
                    document.getDouble("avaliacao"),
                    (StatusFilme) document.get("status")));
        }
        return lista;
    }

    @Override
    public List<Filme> buscarComFiltroDeAno(Integer anoLancamento) {
        List<Filme> lista = new ArrayList<>();

        FindIterable <Document> cursor = filmeCollection.find(Filters.eq("anoLancamento", anoLancamento));

        for (Document document : cursor) {
            lista.add( new Filme(
                    document.getObjectId("_id").toString(),
                    document.getString("titulo"),
                    document.getString("diretor"),
                    document.getString("genero"),
                    document.getInteger("anoLancamento"),
                    document.getInteger("duracaoMinutos"),
                    document.getDouble("avaliacao"),
                    (StatusFilme) document.get("status")));
        }
        return lista;
    }

    @Override
    public List<Filme> buscarComFiltroDeGenero(String genero) {
        List<Filme> lista = new ArrayList<>();

        FindIterable <Document> cursor = filmeCollection.find(Filters.eq("genero", genero));

        for (Document document : cursor) {
            lista.add( new Filme(
                    document.getObjectId("_id").toString(),
                    document.getString("titulo"),
                    document.getString("diretor"),
                    document.getString("genero"),
                    document.getInteger("anoLancamento"),
                    document.getInteger("duracaoMinutos"),
                    document.getDouble("avaliacao"),
                    (StatusFilme) document.get("status")));
        }
        return lista;
    }

    @Override
    public void excluir(String id) {
        filmeCollection.deleteOne(Filters.eq("_id", new ObjectId(id)));
    }
}

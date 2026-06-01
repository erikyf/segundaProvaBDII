package br.com.dao;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

public class FilmeDaoFactory {

    private static final MongoClient mongoClient = MongoClients.create("mongodb://localhost:27017");
    public static FilmeDao filmeDao = null;

    public static FilmeDao getFilmeDao() {
        if (filmeDao == null) {
            filmeDao = new MongoFilmeDao(mongoClient);
        }

        return filmeDao;
    }
}

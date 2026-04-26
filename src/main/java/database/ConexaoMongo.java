package database;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class ConexaoMongo {

    private static MongoDatabase database;

    public static MongoDatabase conectar() {
        if (database == null) {
            MongoClient client = MongoClients.create("mongodb://localhost:27017");
            database = client.getDatabase("escola");
        }
        return database;
    }
}
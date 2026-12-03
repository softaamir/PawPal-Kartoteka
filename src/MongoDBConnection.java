import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoDBConnection {

    private static MongoClient client;

    //povezivanje s bazom podataka
    public static MongoDatabase getDatabase() {
        if (client == null) {
            client = MongoClients.create(System.getenv("MONGODB_URI"));
        }
        return client.getDatabase("PawPalDB");
    }
}
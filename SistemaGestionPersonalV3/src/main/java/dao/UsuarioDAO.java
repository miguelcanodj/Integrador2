package dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import model.Usuario;
import org.bson.Document;
import org.bson.types.ObjectId;

import static com.mongodb.client.model.Filters.eq;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    private final MongoCollection<Document> collection;

    public UsuarioDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        this.collection = db.getCollection("usuarios");
        // Si no hay usuarios, crea el admin por defecto
        if (collection.countDocuments() == 0) {
            crearUsuario(new Usuario(null, "admin", "admin", "Admin"));
        }
    }

    public void crearUsuario(Usuario u) {
        Document doc = new Document("username", u.getUsername())
                .append("password", u.getPassword())
                .append("rol", u.getRol());
        collection.insertOne(doc);
    }

    public Usuario login(String username, String password) {
        Document d = collection.find(eq("username", username)).first();
        if (d != null && d.getString("password").equals(password)) {
            return new Usuario(d.getObjectId("_id").toString(), d.getString("username"), d.getString("password"), d.getString("rol"));
        }
        return null;
    }

    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        for (Document d : collection.find()) {
            lista.add(new Usuario(
                    d.getObjectId("_id").toString(),
                    d.getString("username"),
                    d.getString("password"),
                    d.getString("rol")
            ));
        }
        return lista;
    }
}

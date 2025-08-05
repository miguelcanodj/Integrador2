package dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import model.Novedad;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.*;
import static com.mongodb.client.model.Filters.eq;

public class NovedadDAO {

    private final MongoCollection<Document> collection;

    public NovedadDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        this.collection = db.getCollection("novedades");
    }

    public void crearNovedad(Novedad n) {
        Document doc = new Document("empleadoId", n.getEmpleadoId())
                .append("tipo", n.getTipo())
                .append("fechaInicio", n.getFechaInicio().toString())
                .append("fechaFin", n.getFechaFin().toString())
                .append("observacion", n.getObservacion());

        collection.insertOne(doc);
    }

    public List<Novedad> listarNovedadesPorEmpleado(String empleadoId) {
        List<Novedad> novedades = new ArrayList<>();

        for (Document d : collection.find(eq("empleadoId", empleadoId))) {
            novedades.add(new Novedad(
                    d.getObjectId("_id").toString(),
                    d.getString("empleadoId"),
                    d.getString("tipo"),
                    java.time.LocalDate.parse(d.getString("fechaInicio")),
                    java.time.LocalDate.parse(d.getString("fechaFin")),
                    d.getString("observacion")
            ));
        }

        return novedades;
    }

    public void editarNovedad(Novedad n) {
        collection.updateOne(
                eq("_id", new ObjectId(n.getId())),
                new Document("$set", new Document("tipo", n.getTipo())
                        .append("fechaInicio", n.getFechaInicio().toString())
                        .append("fechaFin", n.getFechaFin().toString())
                        .append("observacion", n.getObservacion()))
        );
    }

    public void eliminarNovedad(String id) {
        collection.deleteOne(eq("_id", new ObjectId(id)));
    }
}

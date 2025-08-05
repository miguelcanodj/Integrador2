package dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import model.Empleado;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.*;
import static com.mongodb.client.model.Filters.eq;

public class EmpleadoDAO {

    private final MongoCollection<Document> collection;

    public EmpleadoDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        this.collection = db.getCollection("empleados");
    }

    public void crearEmpleado(Empleado emp) {
        Document doc = new Document("nombre", emp.getNombre())
                .append("cedula", emp.getCedula())
                .append("cargo", emp.getCargo())
                .append("salario", emp.getSalario())
                .append("fechaIngreso", emp.getFechaIngreso().toString())
                .append("activo", emp.isActivo());

        collection.insertOne(doc);
    }

    public List<Empleado> listarEmpleados() {
        List<Empleado> empleados = new ArrayList<>();

        for (Document d : collection.find()) {
            empleados.add(new Empleado(
                    d.getObjectId("_id").toString(),
                    d.getString("nombre"),
                    d.getString("cedula"),
                    d.getString("cargo"),
                    d.getDouble("salario"),
                    java.time.LocalDate.parse(d.getString("fechaIngreso")),
                    d.getBoolean("activo")
            ));
        }

        return empleados;
    }

    public void actualizarEstado(String id, boolean activo) {
        collection.updateOne(
                eq("_id", new ObjectId(id)),
                new Document("$set", new Document("activo", activo))
        );
    }

    public void editarEmpleado(Empleado emp) {
        collection.updateOne(
                eq("_id", new ObjectId(emp.getId())),
                new Document("$set", new Document("nombre", emp.getNombre())
                        .append("cedula", emp.getCedula())
                        .append("cargo", emp.getCargo())
                        .append("salario", emp.getSalario())
                        .append("fechaIngreso", emp.getFechaIngreso().toString())
                        .append("activo", emp.isActivo()))
        );
    }
}

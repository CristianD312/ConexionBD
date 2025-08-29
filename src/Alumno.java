import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Alumno {
    private int id;
    private String nombre;
    private int edad;

    // Constructor
    public Alumno(int id, String nombre, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
    }

    // Getters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }

    // Método que devuelve una lista de alumnos desde la BD
    public static List<Alumno> obtenerAlumnos() {
        List<Alumno> lista = new ArrayList<>();
        Connection conn = Conexion.getConnection();

        if (conn != null) {
            try {
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT id, nombre, edad FROM alumno");

                while (rs.next()) {
                    int id = rs.getInt("id");
                    String nombre = rs.getString("nombre");
                    int edad = rs.getInt("edad");

                    Alumno a = new Alumno(id, nombre, edad);
                    lista.add(a); // agregamos el objeto a la lista
                }

                conn.close();
            } catch (Exception e) {
                System.out.println(" Error al obtener alumnos: " + e.getMessage());
            }
        }
        return lista;
    }
}

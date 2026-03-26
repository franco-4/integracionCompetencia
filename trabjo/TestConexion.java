public class TestConexion {
    public static void main(String[] args) {
        // Intentar conectar a la base de datos
        if (Conexion.conectar() != null) {
            System.out.println("Conectado correctamente a hirata_db");
        } else {
            System.out.println("No se pudo conectar, revisa usuario, contraseña o IP.");
        }
    }
}
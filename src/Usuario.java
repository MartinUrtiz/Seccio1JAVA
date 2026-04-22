public class Usuario {

    private String nombre;
    private int edad;

    // Constructor 1: sin parámetros
    public Usuario() {
        nombre = "Anónimo";
        edad = 0;
    }

    // Constructor 2: solo nombre
    public Usuario(String nombre) {
        this.nombre = nombre;
        edad = 0;
    }

    // Constructor 3: nombre y edad
    public Usuario(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Sobrecarga: solo correo
    public void actualizarPerfil(String correo) {
        System.out.println("Correo actualizado: " + correo);
    }

    // Sobrecarga: correo y teléfono
    public void actualizarPerfil(String correo, long telefono) {
        System.out.println("Correo: " + correo + " | Tel: " + telefono);
    }

    public String getNombre() { return nombre; }
}
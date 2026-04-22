/**
 * SistemaGestor: gestiona conexiones y configuración
 * general del sistema.
 *
 * @author TuNombre
 * @version 1.0
 */
public class SistemaGestor {

    // static → pertenece a la clase, no a ninguna instancia
    // final  → no puede reasignarse tras la inicialización
    public static final int MAX_CONEXIONES = 10;

    /*
     * Bloque de configuración:
     * Inicializa los parámetros necesarios antes de
     * que el sistema comience a aceptar conexiones.
     */
    public static void configurar() {
        int intentos = 0;     // contador de reintentos
        boolean activo = true; // estado del sistema
        System.out.println("Sistema configurado.");
    }

    /** Imprime el límite máximo de conexiones permitidas. */
    public static void mostrarLimite() {
        System.out.println("Máximo de conexiones: " + MAX_CONEXIONES);
        // MAX_CONEXIONES = 20; → ERROR: campo final, no reasignable
    }
}
public class App {

    public static void main(String[] args) {

        // ── Sección 1 ──────────────────────────────────────────

        // Ejercicios 1.1 y 1.2: SistemaGestor
        System.out.println("=== SistemaGestor ===");
        SistemaGestor.configurar();
        SistemaGestor.mostrarLimite();
        System.out.println("Constante: " + SistemaGestor.MAX_CONEXIONES);

        // Ejercicio 1.3: CuentaBancaria
        System.out.println("\n=== CuentaBancaria ===");
        CuentaBancaria cuenta = new CuentaBancaria("001", 500.0);
        cuenta.depositar(200.0);  // → Depósito exitoso. Saldo: 700.0
        cuenta.depositar(-50.0);  // → Error: el monto debe ser positivo.
        System.out.println("Saldo: " + cuenta.getSaldo());

        // ── Sección 2 ──────────────────────────────────────────

        // Ejercicios 2.1 y 2.3: Reporte
        System.out.println("\n=== Reporte ===");
        Reporte r = new Reporte();
        r.generarEncabezado();
        System.out.println(r.obtenerCuerpo());
        r.agregarSecciones("Introducción", "Análisis", "Conclusión");
        r.agregarSecciones(); // sin argumentos — válido

        // Ejercicio 2.2: Usuario
        System.out.println("\n=== Usuario ===");
        Usuario u1 = new Usuario();
        Usuario u2 = new Usuario("María");
        Usuario u3 = new Usuario("Juan", 25);
        System.out.println("u1: " + u1.getNombre()); // Anónimo
        System.out.println("u2: " + u2.getNombre()); // María
        System.out.println("u3: " + u3.getNombre()); // Juan
        u3.actualizarPerfil("juan@mail.com");
        u3.actualizarPerfil("juan@mail.com", 3001234567L);
    }
}
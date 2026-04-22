public class Reporte {

    // 2.1 — void: produce efecto y no devuelve nada
    public void generarEncabezado() {
        System.out.println("=== REPORTE MENSUAL ===");
        System.out.println("Fecha: 2025-06");
    }

    // 2.1 — con retorno: calcula y entrega un valor al llamador
    public String obtenerCuerpo() {
        return "Ventas totales: $15,000\nUnidades: 320";
    }

    // 2.3 — varargs: acepta 0 o más Strings
    public void agregarSecciones(String... secciones) {
        if (secciones.length == 0) {
            System.out.println("Sin secciones adicionales.");
            return;
        }
        for (String s : secciones) {
            System.out.println("  ▸ " + s);
        }
    }
}
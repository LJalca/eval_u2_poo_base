import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class OrdenTrabajo {
    private String numeroOrden;
    private String cliente;
    private List<LineaOrden> lineas;

    public OrdenTrabajo(String numeroOrden, String cliente) {
        this.numeroOrden = numeroOrden;
        this.cliente = cliente;
        this.lineas = new ArrayList<>();
    }

    public void agregarServicio(Facturable servicio, int cantidad) {
        // TODO 3 (Issue #3): Aplicar COMPOSICION creando internamente new LineaOrden(servicio, cantidad)
        // y agregandolo a 'lineas' unicamente cuando servicio != null y cantidad > 0.
        if (servicio == null || cantidad <= 0) return;
        lineas.add(new LineaOrden(servicio, cantidad));
    }

    public double calcularTotal() {
        // TODO 3 (Issue #3): Recorrer la lista 'lineas' y acumular linea.calcularSubtotal() de forma polimorfica.
        double total = 0.0;
        for (LineaOrden linea : lineas) {
            total += linea.calcularSubtotal();
      }
        return total;
    }

    public void mostrarOrden() {
        System.out.println("Orden " + numeroOrden + " | Cliente: " + cliente + " | Lineas: " + lineas.size());
        for (LineaOrden linea : lineas) {
            System.out.println(" - " + linea.obtenerLinea());
        }
        System.out.println("Total Orden: $" + String.format(Locale.US, "%.2f", calcularTotal()));
    }
}

import java.util.Locale;

public class ServicioPreventivo extends ServicioBase {
    private double recargoInsumos;

    public ServicioPreventivo(String codigo, String descripcion, double tarifaBase, double recargoInsumos) {
        super(codigo, descripcion, tarifaBase);
        // TODO 1 (Issue #1): Validar que recargoInsumos sea >= 0 y asignarlo a this.recargoInsumos.
        this.recargoInsumos = recargoInsumos >= 0 ? recargoInsumos : 0.0;
    }

    @Override
    public double calcularCosto() {
        // TODO 1 (Issue #1): Retornar la suma de tarifaBase + recargoInsumos.
       return tarifaBase + recargoInsumos;
    }

    @Override
    public String obtenerResumen() {
        // TODO 1 (Issue #1): Reutilizar super.obtenerResumen() y concatenar " (Preventivo) $" + String.format(Locale.US, "%.2f", calcularCosto()).
        return super.obtenerResumen() + " (Preventivo) $" + String.format(Locale.US, "%.2f", calcularCosto());
    }
}

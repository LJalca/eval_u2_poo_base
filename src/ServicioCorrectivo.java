import java.util.Locale;

public class ServicioCorrectivo extends ServicioBase {
    private int horasManoObra;
    private double costoPorHora;

    public ServicioCorrectivo(String codigo, String descripcion, double tarifaBase, int horasManoObra, double costoPorHora) {
        super(codigo, descripcion, tarifaBase);
        // TODO 2 (Issue #2): Validar (>= 0) y asignar this.horasManoObra y this.costoPorHora.
        this.horasManoObra = horasManoObra >= 0 ? horasManoObra : 0;
        this.costoPorHora = costoPorHora >= 0 ? costoPorHora : 0.0;
    }

    @Override
    public double calcularCosto() {
        // TODO 2 (Issue #2): Retornar tarifaBase + (horasManoObra * costoPorHora).
        return tarifaBase + (horasManoObra * costoPorHora);
    }

    @Override
    public String obtenerResumen() {
        // TODO 2 (Issue #2): Reutilizar super.obtenerResumen() y concatenar " (Correctivo) $" + String.format(Locale.US, "%.2f", calcularCosto()).
        return super.obtenerResumen() + " (Correctivo) $" + String.format(Locale.US, "%.2f", calcularCosto());
    }
}

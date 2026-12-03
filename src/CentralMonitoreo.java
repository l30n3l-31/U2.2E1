import java.util.ArrayList;
import java.util.List;

public class CentralMonitoreo {
    private List<Alerta> incidentesActivos;

    public CentralMonitoreo() {
        this.incidentesActivos = new ArrayList<>();
    }

    public void procesarAlerta(Alerta alerta) {
        if (alerta == null) {
            return;
        }
        incidentesActivos.add(alerta);
        System.out.println("[CentralMonitoreo] Protocolo activado para -> " + alerta);
    }

    public void mostrarReporteAlertas() {
        System.out.println("=== Reporte de Incidentes Activos (" + incidentesActivos.size() + ") ===");
        for (Alerta a : incidentesActivos) {
            System.out.println("  - " + a);
        }
    }
}
public class Main {
    public static void main(String[] args) {
        CentralMonitoreo central = new CentralMonitoreo();
        SensorPerimetral sensorNorte = new SensorPerimetral("Cerco Norte", "Barrera Infrarroja", central);
        SensorPerimetral sensorSur = new SensorPerimetral("Portón Sur", "Cámara Movimiento", central);

        sensorNorte.detectarMovimiento();
        sensorSur.detectarMovimiento();
        central.mostrarReporteAlertas();
    }
}

public class SensorPerimetral {
    private String idZona;
    private String tipoSensor;
    private CentralMonitoreo central;

    public SensorPerimetral(String idZona, String tipoSensor, CentralMonitoreo central) {
        this.idZona = idZona;
        this.tipoSensor = tipoSensor;
        this.central = central;
    }

    public void detectarMovimiento() {
        System.out.println("[Sensor " + tipoSensor + " - " + idZona + "] Movimiento detectado. Enviando alerta...");
        Alerta alerta = new Alerta(idZona, tipoSensor);
        central.procesarAlerta(alerta);
    }
}
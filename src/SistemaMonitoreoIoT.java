public class SistemaMonitoreoIoT {
    public static void main(String[] args) throws InterruptedException {
        // TODO: Configurar el sistema completo
        // 1. Obtener instancia del GestorSensores
        // 2. Registrar sensores de diferentes tipos
        // 3. Configurar observadores
        // 4. Probar diferentes estrategias de análisis
        // 5. Simular actualizaciones de sensores

        // Configuración inicial
        GestorSensores gestor = GestorSensores.obtenerInstancia();
        NotificadorAlertas notificador = NotificadorAlertas.obtenerInstancia();

        // Registrar observadores
        notificador.registrarObservador(new NotificadorEmail());
        notificador.registrarObservador(new NotificadorDashboard());
        notificador.registrarObservador(new NotificadorSMS());
        notificador.registrarObservador(new RegistradorLogs());

        // Registrar sensores
        Sensor sensorTemperatura = new Sensor("TEMP-CAL", "temperatura", 50.0, "Caldera");
        Sensor sensorVibracion = new Sensor("VIB-XBX", "vibracion", 2.0, "Control de Xbox");
        Sensor sensorEnergia = new Sensor("ENER-CFE", "energia", 800.0, "CFE");
        Sensor sensorCalidadAire = new Sensor("CAIR-RUM", "calidad_aire", 50.0, "Rumorosa");
        Sensor sensorHumedad = new Sensor("HUM-ROS", "humedad", 40.0, "Rosarito");

        gestor.registrarSensor(sensorTemperatura);
        gestor.registrarSensor(sensorVibracion);
        gestor.registrarSensor(sensorEnergia);
        gestor.registrarSensor(sensorCalidadAire);
        gestor.registrarSensor(sensorHumedad);

        System.out.println("\n=== 🔬 SIMULANDO LECTURAS DE SENSORES ===\n");

        System.out.println("--- LECTURAS ---");

        // Lecturas y estrategias de temperatura
        gestor.actualizarValorSensor("TEMP-CAL", 45.0);
        Thread.sleep(200);
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisTemperatura());

        gestor.actualizarValorSensor("TEMP-CAL", 60.0);
        Thread.sleep(200);
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisTemperatura());

        gestor.actualizarValorSensor("TEMP-CAL", 85.0);
        Thread.sleep(200);
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisTemperatura());

        // Lecturas y estrategias de vibración
        gestor.actualizarValorSensor("VIB-XBX", 2.0);
        Thread.sleep(200);
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisVibracion());

        gestor.actualizarValorSensor("VIB-XBX", 4.5);
        Thread.sleep(200);
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisVibracion());

        gestor.actualizarValorSensor("VIB-XBX", 6.5);
        Thread.sleep(200);
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisVibracion());

        // Lecturas y estrategias de energia
        gestor.actualizarValorSensor("ENER-CFE", 800.0);
        Thread.sleep(200);
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisEnergia());

        gestor.actualizarValorSensor("ENER-CFE", 1200.0);
        Thread.sleep(200);
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisEnergia());

        // Lecturas de calidad del aire
        gestor.actualizarValorSensor("CAIR-RUM", 20.0);
        Thread.sleep(200);
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisCalidadAire());

        gestor.actualizarValorSensor("CAIR-RUM", 50.0);
        Thread.sleep(200);
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisCalidadAire());

        gestor.actualizarValorSensor("CAIR-RUM", 95.0);
        Thread.sleep(200);
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisCalidadAire());

        // Lectura de humedad
        gestor.actualizarValorSensor("HUM-ROS", 20.0);
        Thread.sleep(200);
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisHumedad());

        gestor.actualizarValorSensor("HUM-ROS", 50.0);
        Thread.sleep(200);
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisHumedad());

        gestor.actualizarValorSensor("HUM-ROS", 90.0);
        Thread.sleep(200);
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisHumedad());

        System.out.println("\n=== 📊 ESTADÍSTICAS FINALES ===");
        System.out.println("Sensores registrados: " + gestor.obtenerCantidadSensores());
        System.out.println("Observadores activos: " + notificador.obtenerCantidadObservadores());

        System.out.println("\n=== 🏁 FIN PRUEBA SISTEMA IoT ===");
    }
}
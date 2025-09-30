import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class GestorSensores {
    private static GestorSensores instancia;
    private Map<String, Sensor> sensores;

    private GestorSensores() {
        this.sensores = new ConcurrentHashMap<>();
        System.out.println("🔧 Gestor de Sensores inicializado");
    }

    public static GestorSensores obtenerInstancia() {
        if (instancia == null) {
            synchronized (GestorSensores.class) {
                if (instancia == null) {
                    instancia = new GestorSensores();
                }
            }
        }
        return instancia;
    }

    public void registrarSensor(Sensor sensor) {
        sensores.put(sensor.getId(), sensor);
        System.out.println("✅ Sensor registrado: " + sensor.getId() + " en " + sensor.getUbicacion());
    }

    public void actualizarValorSensor(String idSensor, double nuevoValor) {
        Sensor sensor = sensores.get(idSensor);
        if (sensor != null) {
            sensor.setValor(nuevoValor);
            sensor.setUltimaActualizacion(new Date());
            System.out.println("📊 Sensor " + idSensor + " actualizado: " + nuevoValor);

            // Notificar a los observadores
            NotificadorAlertas.obtenerInstancia().verificarYNotificar(sensor);
        } else {
            System.out.println("❌ Sensor no encontrado: " + idSensor);
        }
    }

    public Sensor obtenerSensor(String idSensor) {
        return sensores.get(idSensor);
    }

    public void eliminarSensor(String idSensor) {
        sensores.remove(idSensor);
        System.out.println("🗑️ Sensor eliminado: " + idSensor);
    }

    public List<Sensor> obtenerTodosSensores() {
        return new ArrayList<>(sensores.values());
    }

    public int obtenerCantidadSensores() {
        return sensores.size();
    }

    public List<Sensor> obtenerSensoresPorTipo(String tipo) {
        if (tipo == null || tipo.isEmpty()) {
            return new ArrayList<>();
        }
        return sensores.values().stream()
                .filter(s -> s.getTipo().equalsIgnoreCase(tipo))
                .toList();
    }

    public void obtenerEstadisticas() {
        if (sensores.isEmpty()) {
            System.out.println("No hay sensores registrados en el sistema.");
            return;
        }

        System.out.println("Estadísticas de sensores:");
        for (Sensor sensor : sensores.values()) {
            System.out.println("-----------------------------------");
            System.out.println("ID: " + sensor.getId());
            System.out.println("Tipo: " + sensor.getTipo());
            System.out.println("Valor: " + sensor.getValor());
            System.out.println("Ubicación: " + sensor.getUbicacion());
            System.out.println("Última actualización: " + sensor.getUltimaActualizacion());
        }
        System.out.println("-----------------------------------");
    }

}
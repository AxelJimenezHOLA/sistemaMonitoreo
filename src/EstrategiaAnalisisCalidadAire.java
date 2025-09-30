import java.util.Date;

public class EstrategiaAnalisisCalidadAire implements EstrategiaAnalisis {
    @Override
    public Alerta analizar(Sensor sensor) {
        if (!"calidad_aire".equals(sensor.getTipo())) return null;

        double valor = sensor.getValor();
        if (valor > Integer.MIN_VALUE && valor <= 33) {
            return new Alerta(
                    sensor.getId(),
                    "🍃 CALIDAD DE AIRE ACEPTABLE: " + valor + "mg/m³ en " + sensor.getUbicacion(),
                    NivelAlerta.INFORMATIVO,
                    new Date()
            );
        } else if (valor > 33 && valor <= 79) {
            return new Alerta(
                    sensor.getId(),
                    "🚬 CALIDAD DE AIRE MALA: " + valor + "mg/m³ en " + sensor.getUbicacion(),
                    NivelAlerta.ADVERTENCIA,
                    new Date()
            );
        } else if (valor > 79) {
            return new Alerta(
                    sensor.getId(),
                    "☢️ CALIDAD DE AIRE PELIGROSA: " + valor + "mg/m³ en " + sensor.getUbicacion(),
                    NivelAlerta.ADVERTENCIA,
                    new Date()
            );
        }
        return null;
    }
}
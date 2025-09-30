import java.util.Date;

public class EstrategiaAnalisisHumedad implements EstrategiaAnalisis {
    @Override
    public Alerta analizar(Sensor sensor) {
        if (!"humedad".equals(sensor.getTipo())) return null;

        double valor = sensor.getValor();
        if (valor > Integer.MIN_VALUE && valor <= 39) {
            return new Alerta(
                    sensor.getId(),
                    "🏜️ AMBIENTE SECO: " + valor + "% de humedad en " + sensor.getUbicacion(),
                    NivelAlerta.ADVERTENCIA,
                    new Date()
            );
        } else if (valor > 39 && valor <= 60) {
            return new Alerta(
                    sensor.getId(),
                    "🌤️ AMBIENTE AGRADABLE: " + valor + "% de humedad en " + sensor.getUbicacion(),
                    NivelAlerta.INFORMATIVO,
                    new Date()
            );
        } else {
            return new Alerta(
                    sensor.getId(),
                    "💦 AMBIENTE HUMEDO: " + valor + "% de humedad en " + sensor.getUbicacion(),
                    NivelAlerta.ADVERTENCIA,
                    new Date()
            );
        }
    }
}
public class NotificadorEmail implements ObservadorAlerta {
    @Override
    public void actualizar(Alerta alerta) {
        String prefijo = switch (alerta.getNivel()) {
            case CRITICO -> "🚨 CRÍTICO - ";
            case ADVERTENCIA -> "⚠️ ADVERTENCIA - ";
            case INFORMATIVO -> "ℹ️ INFORMATIVO - ";
        };
        System.out.println("📧 ENVIANDO EMAIL - " + prefijo + alerta.getMensaje());
        // Lógica real de envío de email
    }

    @Override
    public String obtenerTipoObservador() {
        return "NotificadorEmail";
    }
}
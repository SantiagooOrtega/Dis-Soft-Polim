import java.time.LocalDate;

public class NotificacionSMS extends Notificacion {

    private String numeroTelefono;
    private String operador;

    public NotificacionSMS(String codigo, String destinatario, String mensaje,
                           LocalDate fechaEnvio, String estado, TipoNotificacion tipo,
                           String numeroTelefono, String operador) {
        super(codigo, destinatario, mensaje, fechaEnvio, estado, tipo);
        this.numeroTelefono = numeroTelefono;
        this.operador = operador;
    }

    // Getters
    public String getNumeroTelefono() { return numeroTelefono; }
    public String getOperador() { return operador; }

    // Setters
    public void setNumeroTelefono(String numeroTelefono) { this.numeroTelefono = numeroTelefono; }
    public void setOperador(String operador) { this.operador = operador; }

    @Override
    public void enviar() {
        System.out.println("=== Enviando SMS ===");
        System.out.println("Número:   " + numeroTelefono);
        System.out.println("Operador: " + operador);
        System.out.println("Mensaje:  " + getMensaje());
        System.out.println("SMS enviado exitosamente al número " + numeroTelefono + " vía " + operador);
    }
}

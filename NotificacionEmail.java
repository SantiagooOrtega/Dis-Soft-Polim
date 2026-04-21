import java.time.LocalDate;

public class NotificacionEmail extends Notificacion {

    private String asunto;
    private String emailDestinatario;
    private String cc;

    public NotificacionEmail(String codigo, String destinatario, String mensaje,
                             LocalDate fechaEnvio, String estado, TipoNotificacion tipo,
                             String asunto, String emailDestinatario, String cc) {
        super(codigo, destinatario, mensaje, fechaEnvio, estado, tipo);
        this.asunto = asunto;
        this.emailDestinatario = emailDestinatario;
        this.cc = cc;
    }

    // Getters
    public String getAsunto() { return asunto; }
    public String getEmailDestinatario() { return emailDestinatario; }
    public String getCc() { return cc; }

    // Setters
    public void setAsunto(String asunto) { this.asunto = asunto; }
    public void setEmailDestinatario(String emailDestinatario) { this.emailDestinatario = emailDestinatario; }
    public void setCc(String cc) { this.cc = cc; }

    @Override
    public void enviar() {
        System.out.println("=== Enviando Email ===");
        System.out.println("Para:   " + emailDestinatario);
        System.out.println("CC:     " + cc);
        System.out.println("Asunto: " + asunto);
        System.out.println("Cuerpo: " + getMensaje());
        System.out.println("Email enviado exitosamente a " + emailDestinatario);
    }
}

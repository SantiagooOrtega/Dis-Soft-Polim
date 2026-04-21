import java.time.LocalDate;

public class NotificacionApp extends Notificacion {

    private String idDispositivo;
    private String tokenPush;
    private String nombreApp;

    public NotificacionApp(String codigo, String destinatario, String mensaje,
                           LocalDate fechaEnvio, String estado, TipoNotificacion tipo,
                           String idDispositivo, String tokenPush, String nombreApp) {
        super(codigo, destinatario, mensaje, fechaEnvio, estado, tipo);
        this.idDispositivo = idDispositivo;
        this.tokenPush = tokenPush;
        this.nombreApp = nombreApp;
    }

    // Getters
    public String getIdDispositivo() { return idDispositivo; }
    public String getTokenPush() { return tokenPush; }
    public String getNombreApp() { return nombreApp; }

    // Setters
    public void setIdDispositivo(String idDispositivo) { this.idDispositivo = idDispositivo; }
    public void setTokenPush(String tokenPush) { this.tokenPush = tokenPush; }
    public void setNombreApp(String nombreApp) { this.nombreApp = nombreApp; }

    @Override
    public void enviar() {
        System.out.println("=== Enviando Notificación App ===");
        System.out.println("Dispositivo: " + idDispositivo);
        System.out.println("Aplicación:  " + nombreApp);
        System.out.println("Mensaje:     " + getMensaje());
        System.out.println("Notificación push enviada exitosamente al dispositivo " + idDispositivo + " en " + nombreApp);
    }
}

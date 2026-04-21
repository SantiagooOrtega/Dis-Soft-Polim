import java.time.LocalDate;

public abstract class Notificacion {

    private String codigo;
    private String destinatario;
    private String mensaje;
    private LocalDate fechaEnvio;
    private String estado;
    private TipoNotificacion tipo;

    public Notificacion(String codigo, String destinatario, String mensaje,
                        LocalDate fechaEnvio, String estado, TipoNotificacion tipo) {
        this.codigo = codigo;
        this.destinatario = destinatario;
        this.mensaje = mensaje;
        this.fechaEnvio = fechaEnvio;
        this.estado = estado;
        this.tipo = tipo;
    }

    // Getters
    public String getCodigo() { return codigo; }
    public String getDestinatario() { return destinatario; }
    public String getMensaje() { return mensaje; }
    public LocalDate getFechaEnvio() { return fechaEnvio; }
    public String getEstado() { return estado; }
    public TipoNotificacion getTipo() { return tipo; }

    // Setters
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public void setDestinatario(String destinatario) { this.destinatario = destinatario; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    public void setFechaEnvio(LocalDate fechaEnvio) { this.fechaEnvio = fechaEnvio; }
    public void setEstado(String estado) { this.estado = estado; }
    public void setTipo(TipoNotificacion tipo) { this.tipo = tipo; }

    // Método concreto
    public void mostrarInfo() {
        System.out.println("Código:       " + codigo);
        System.out.println("Destinatario: " + destinatario);
        System.out.println("Mensaje:      " + mensaje);
        System.out.println("Fecha envío:  " + fechaEnvio);
        System.out.println("Estado:       " + estado);
        System.out.println("Tipo:         " + tipo + " - " + tipo.getDescripcion());
    }

    // Método abstracto
    public abstract void enviar();
}

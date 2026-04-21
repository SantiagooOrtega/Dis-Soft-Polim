public enum TipoNotificacion {

    PUBLICACION_CALIFICACIONES("Publicación de calificaciones"),
    RECORDATORIO_PAGO("Recordatorio de pago"),
    CANCELACION_CLASE("Cancelación de clase"),
    CONFIRMACION_INSCRIPCION("Confirmación de inscripción");

    private final String descripcion;

    TipoNotificacion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}

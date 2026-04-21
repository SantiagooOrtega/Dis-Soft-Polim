import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Notificacion> notificaciones = new ArrayList<>();

        notificaciones.add(new NotificacionEmail(
                "NE001", "Ana García", "Sus calificaciones ya están disponibles.",
                LocalDate.of(2026, 4, 21), "enviado", TipoNotificacion.PUBLICACION_CALIFICACIONES,
                "Publicación de calificaciones", "ana.garcia@email.com", "coordinacion@escuela.com"
        ));

        notificaciones.add(new NotificacionSMS(
                "NS001", "Carlos López", "Recuerde realizar su pago antes del 30 de abril.",
                LocalDate.of(2026, 4, 21), "pendiente", TipoNotificacion.RECORDATORIO_PAGO,
                "+573001234567", "Claro"
        ));

        notificaciones.add(new NotificacionApp(
                "NA001", "María Torres", "La clase del jueves ha sido cancelada.",
                LocalDate.of(2026, 4, 21), "enviado", TipoNotificacion.CANCELACION_CLASE,
                "DISP-00123", "token-abc-xyz-789", "EduApp"
        ));

        notificaciones.add(new NotificacionEmail(
                "NE002", "Luis Pérez", "Tu inscripción al curso de Java ha sido confirmada.",
                LocalDate.of(2026, 4, 21), "enviado", TipoNotificacion.CONFIRMACION_INSCRIPCION,
                "Confirmación de inscripción", "luis.perez@email.com", ""
        ));

        for (Notificacion n : notificaciones) {
            System.out.println("========================================");
            n.mostrarInfo();
            System.out.println("----------------------------------------");
            n.enviar();
            System.out.println();
        }
    }
}

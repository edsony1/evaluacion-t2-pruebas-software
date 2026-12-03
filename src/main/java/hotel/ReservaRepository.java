package hotel;

import java.time.LocalDate;

public interface ReservaRepository {
    boolean guardarReserva(String habitacion, String cliente, LocalDate fechaReserva);
}
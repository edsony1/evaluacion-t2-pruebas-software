package hotel;

import java.time.LocalDate;

public interface ReservaRepository {
    void guardar(String habitacion, String cliente, LocalDate fechaReserva);
}
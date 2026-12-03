package hotel;

import java.time.LocalDate;

public class ReservaService {

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrarHabitacion(String habitacion, String cliente, LocalDate fechaReserva) {
        if (habitacion == null || habitacion.isBlank()
                || cliente == null || cliente.isBlank()
                || fechaReserva == null) {
            return "Debe ingresar los datos requeridos";
        }
        if (!habitacion.matches("[1-3][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }
        long letras = cliente.chars().filter(Character::isLetter).count();
        if (letras < 4) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }
        if (!fechaReserva.isAfter(LocalDate.now())) {
            return "La fecha de reserva debe ser futura";
        }
        reservaRepository.guardar(habitacion, cliente, fechaReserva);
        return "Reserva exitosa";
    }
}
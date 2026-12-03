package hotel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class ReservaServiceTest {

    @Mock
    private ReservaRepository reservaRepository;

    @InjectMocks
    private ReservaService reservaService;

    @Test
    void test1_campoEnBlancoDebeMostrarMensajeError() {
        String resultado = reservaService.registrarHabitacion(
                "",
                "Carlos Perez",
                LocalDate.now().plusDays(1)
        );

        assertEquals("Debe ingresar los datos requeridos", resultado);
    }

    @Test
    void test2_habitacionInvalidaDebeMostrarMensajeError() {
        String resultado = reservaService.registrarHabitacion(
                "401",
                "Carlos Perez",
                LocalDate.now().plusDays(1)
        );

        assertEquals("Ingrese una habitación valida", resultado);
    }

    @Test
    void test3_clienteConMenosDeCuatroLetrasDebeMostrarMensajeError() {
        String resultado = reservaService.registrarHabitacion(
                "101",
                "Ana",
                LocalDate.now().plusDays(1)
        );

        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
    }

    @Test
    void test4_fechaNoFuturaDebeMostrarMensajeError() {
        String resultado = reservaService.registrarHabitacion(
                "101",
                "Carlos Perez",
                LocalDate.now()
        );

        assertEquals("La fecha de reserva debe ser futura", resultado);
    }

    @Test
    void test5_reservaValidaDebeGuardarYMostrarMensajeExito() {
        LocalDate fechaFutura = LocalDate.now().plusDays(2);

        String resultado = reservaService.registrarHabitacion(
                "205",
                "Lucia Mendoza",
                fechaFutura
        );

        assertEquals("Reserva exitosa", resultado);
        verify(reservaRepository, times(1)).guardar("205", "Lucia Mendoza", fechaFutura);
    }
}
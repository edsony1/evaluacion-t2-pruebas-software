package hotel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

imSport java.time.LocalDate;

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
}
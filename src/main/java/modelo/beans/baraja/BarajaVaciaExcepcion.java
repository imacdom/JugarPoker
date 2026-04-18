package modelo.beans.baraja;

public class BarajaVaciaExcepcion extends IndexOutOfBoundsException {
    public BarajaVaciaExcepcion(String message) {
        super(message);
    }
}

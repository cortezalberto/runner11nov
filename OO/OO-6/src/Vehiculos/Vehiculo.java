package Vehiculos;
import Componentes.*;
import java.util.List;

/**
 *
 * @author Pablo
 */
public interface Vehiculo {
    public Motor getMotor();
    public Chasis getChasis();
    public List<Rueda> getRuedas();
    public void ponerMotor(Motor motor);
    public void ponerRueda(Rueda rueda);
}

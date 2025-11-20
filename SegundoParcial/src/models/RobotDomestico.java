package models;

public class RobotDomestico extends Robot {
    private int cantTareas;

    public RobotDomestico(String nombre, int nivelEnergia, int numeroSerie, int cantTareas) throws DatosInvalidosException {
        super(nombre, nivelEnergia, numeroSerie);
        if (cantTareas < 0) throw new DatosInvalidosException("Las tareas no pueden ser negativas.");
        this.cantTareas = cantTareas;
    }

    public int getCantTareas() { return cantTareas; }

    @Override
    public String getTipo() { return "Doméstico"; }

    @Override
    public String toString() {
        return super.toString() + " - Tareas: " + cantTareas;
    }
}
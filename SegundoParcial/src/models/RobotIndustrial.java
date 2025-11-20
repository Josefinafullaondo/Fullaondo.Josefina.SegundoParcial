package models;

public class RobotIndustrial extends Robot {
    private double cargaMaxima;

    public RobotIndustrial(String nombre, int nivelEnergia, int numeroSerie, double cargaMaxima) throws DatosInvalidosException {
        super(nombre, nivelEnergia, numeroSerie);
        if (cargaMaxima < 0) throw new DatosInvalidosException("La carga no puede ser negativa.");
        this.cargaMaxima = cargaMaxima;
    }

    public double getCargaMaxima() { return cargaMaxima; }

    @Override
    public String getTipo() { return "Industrial"; }

    @Override
    public String toString() {
        return super.toString() + " - Carga Máx: " + cargaMaxima + "kg";
    }
}
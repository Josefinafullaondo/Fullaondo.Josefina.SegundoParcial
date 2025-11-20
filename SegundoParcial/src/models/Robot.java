package models;

import java.io.Serializable;

public abstract class Robot implements Serializable {
    private String nombre;
    private int nivelEnergia;
    private int numeroSerie;

    public Robot(String nombre, int nivelEnergia, int numeroSerie) throws DatosInvalidosException {
        if (numeroSerie < 0) throw new DatosInvalidosException("El número de serie debe ser positivo.");
        setNivelEnergia(nivelEnergia);
        this.nombre = nombre;
        this.numeroSerie = numeroSerie;
    }

    public void setNivelEnergia(int nivelEnergia) throws DatosInvalidosException {
        if (nivelEnergia < 0 || nivelEnergia > 100) {
            throw new DatosInvalidosException("El nivel de energía debe estar entre 0 y 100.");
        }
        this.nivelEnergia = nivelEnergia;
    }

    public String getNombre() { return nombre; }
    public int getNivelEnergia() { return nivelEnergia; }
    public int getNumeroSerie() { return numeroSerie; }
    
    public abstract String getTipo();

    @Override
    public String toString() {
        return String.format("[%s] %s (Serie: %d) - Energía: %d%%", getTipo(), nombre, numeroSerie, nivelEnergia);
    }
}
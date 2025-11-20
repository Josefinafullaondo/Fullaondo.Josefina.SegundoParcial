package models;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class GestorRobots {

    private List<RobotDomestico> domesticos;
    private List<RobotIndustrial> industriales;

    private final Gson gson;
    private final GsonBuilder gsonb;

  
    private final Type typeDomestico = new TypeToken<List<RobotDomestico>>() {}.getType();
    private final Type typeIndustrial = new TypeToken<List<RobotIndustrial>>() {}.getType();

    private static final String FILE_DOMESTICOS = "robots_domesticos.json";
    private static final String FILE_INDUSTRIALES = "robots_industriales.json";

    public GestorRobots() {
        this.domesticos = new ArrayList<>();
        this.industriales = new ArrayList<>();
        this.gson = new Gson();
        this.gsonb = new GsonBuilder();
        cargarDatos();
    }

    
    public List<Robot> getInventarioGlobal() {
        List<Robot> todos = new ArrayList<>();
        todos.addAll(domesticos);
        todos.addAll(industriales);
        return todos;
    }

    public void agregarRobot(Robot nuevo) throws RobotDuplicadoException {
    
        validarUnicidad(nuevo.getNumeroSerie(), null);

        if (nuevo instanceof RobotDomestico) {
            domesticos.add((RobotDomestico) nuevo);
            guardarDomesticos();
        } else if (nuevo instanceof RobotIndustrial) {
            industriales.add((RobotIndustrial) nuevo);
            guardarIndustriales();
        }
    }

    public void modificarRobot(Robot original, Robot modificado) throws RobotDuplicadoException {
        
        if (original.getNumeroSerie() != modificado.getNumeroSerie()) {
            validarUnicidad(modificado.getNumeroSerie(), null);
        }

       
        if (original instanceof RobotDomestico && modificado instanceof RobotDomestico) {
            int index = domesticos.indexOf(original);
            if (index != -1) {
                domesticos.set(index, (RobotDomestico) modificado);
                guardarDomesticos();
            }
        } else if (original instanceof RobotIndustrial && modificado instanceof RobotIndustrial) {
            int index = industriales.indexOf(original);
            if (index != -1) {
                industriales.set(index, (RobotIndustrial) modificado);
                guardarIndustriales();
            }
        }
    }

    public void eliminarRobot(Robot robot) {
        if (robot instanceof RobotDomestico) {
            domesticos.remove(robot);
            guardarDomesticos();
        } else if (robot instanceof RobotIndustrial) {
            industriales.remove(robot);
            guardarIndustriales();
        }
    }

    
    private void validarUnicidad(int numeroSerie, Robot ignorarEste) throws RobotDuplicadoException {
        for (Robot r : getInventarioGlobal()) {
            if (r != ignorarEste && r.getNumeroSerie() == numeroSerie) {
                throw new RobotDuplicadoException("El número de serie " + numeroSerie + " ya existe.");
            }
        }
    }

    
    private void guardarDomesticos() {
        try (FileWriter writer = new FileWriter(FILE_DOMESTICOS)) {
            gsonb.setPrettyPrinting().create().toJson(domesticos, typeDomestico, writer);
        } catch (IOException e) {
            System.err.println("Error guardando domésticos: " + e.getMessage());
        }
    }

    private void cargarDomesticos() {
        try (FileReader reader = new FileReader(FILE_DOMESTICOS)) {
            List<RobotDomestico> cargados = gson.fromJson(reader, typeDomestico);
            if (cargados != null) {
                this.domesticos = cargados;
            }
        } catch (IOException e) {
            System.out.println("Archivo domésticos no encontrado o vacío (se creará nuevo).");
        }
    }

    
    private void guardarIndustriales() {
        try (FileWriter writer = new FileWriter(FILE_INDUSTRIALES)) {
            gsonb.setPrettyPrinting().create().toJson(industriales, typeIndustrial, writer);
        } catch (IOException e) {
            System.err.println("Error guardando industriales: " + e.getMessage());
        }
    }

    private void cargarIndustriales() {
        try (FileReader reader = new FileReader(FILE_INDUSTRIALES)) {
            List<RobotIndustrial> cargados = gson.fromJson(reader, typeIndustrial);
            if (cargados != null) {
                this.industriales = cargados;
            }
        } catch (IOException e) {
            System.out.println("Archivo industriales no encontrado o vacío (se creará nuevo).");
        }
    }

    private void cargarDatos() {
        cargarDomesticos();
        cargarIndustriales();
    }
    
    
    public void exportarBajaEnergiaCSV(String ruta, List<Robot> listaFiltrada) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
            bw.write("TIPO,SERIE,NOMBRE,ENERGIA,EXTRA\n");
            for (Robot r : listaFiltrada) {
                String extra = (r instanceof RobotDomestico) ? 
                               String.valueOf(((RobotDomestico)r).getCantTareas()) : 
                               String.valueOf(((RobotIndustrial)r).getCargaMaxima());
                
                String linea = String.format("%s,%d,%s,%d,%s",
                        r.getTipo(), r.getNumeroSerie(), r.getNombre(), r.getNivelEnergia(), extra);
                bw.write(linea);
                bw.newLine();
            }
        }
    }
}
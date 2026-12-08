package servicios;

import contratos.Buceador;
import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;
import contratos.Trepador;
import contratos.Volador;
import java.util.ArrayList;
import java.util.HashMap;
import modelo.Animal;

public class ParqueFauna {
    private ArrayList<Animal> animales = new ArrayList<Animal>();
    private HashMap<Integer, Animal> animalesPorId = new HashMap<Integer, Animal>();
    private ArrayList<Volador> voladores = new ArrayList<Volador>();
    private ArrayList<Nadador> nadadores = new ArrayList<Nadador>();
    private ArrayList<Caminante> caminantes = new ArrayList<Caminante>();
    private ArrayList<Trepador> trepadores = new ArrayList<Trepador>();
    private ArrayList<Corredor> corredores = new ArrayList<Corredor>();
    private ArrayList<Buceador> buceadores = new ArrayList<Buceador>();
    private int siguienteId = 1;

    public ArrayList<Animal> getAnimales() {
        return animales;
    }

    public HashMap<Integer, Animal> getAnimalesPorId() {
        return animalesPorId;
    }

    public ArrayList<Volador> getVoladores() {
        return voladores;
    }

    public ArrayList<Nadador> getNadadores() {
        return nadadores;
    }

    public ArrayList<Caminante> getCaminantes() {
        return caminantes;
    }

    public ArrayList<Trepador> getTrepadores() {
        return trepadores;
    }

    public ArrayList<Corredor> getCorredores() {
        return corredores;
    }

    public ArrayList<Buceador> getBuceadores() {
        return buceadores;
    }

    public int nuevoId() {
        while (animalesPorId.containsKey(siguienteId)) {
            siguienteId++;
        }
        int id = siguienteId;
        siguienteId++;
        return id;
    }

    public boolean registrar(Animal animal) {
        if (animal == null) {
            return false;
        }
        if (animalesPorId.containsKey(animal.getId())) {
            System.out.println("Ya existe un animal con el ID " + animal.getId() + ".");
            return false;
        }
        animales.add(animal);
        animalesPorId.put(animal.getId(), animal);
        if (animal instanceof Volador) {
            voladores.add((Volador) animal);
        }
        if (animal instanceof Nadador) {
            nadadores.add((Nadador) animal);
        }
        if (animal instanceof Caminante) {
            caminantes.add((Caminante) animal);
        }
        if (animal instanceof Trepador) {
            trepadores.add((Trepador) animal);
        }
        if (animal instanceof Corredor) {
            corredores.add((Corredor) animal);
        }
        if (animal instanceof Buceador) {
            buceadores.add((Buceador) animal);
        }
        System.out.println("Animal registrado con el ID " + animal.getId() + ".");
        return true;
    }

    public Animal buscarPorId(int id) {
        return animalesPorId.get(id);
    }

    public ArrayList<Animal> buscarPorNombre(String nombre) {
        ArrayList<Animal> encontrados = new ArrayList<Animal>();
        for (Animal animal : animales) {
            if (animal.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                encontrados.add(animal);
            }
        }
        return encontrados;
    }

    public boolean eliminar(int id) {
        Animal animal = animalesPorId.remove(id);
        if (animal == null) {
            System.out.println("No existe un animal con ese ID.");
            return false;
        }
        animales.remove(animal);
        voladores.remove(animal);
        nadadores.remove(animal);
        caminantes.remove(animal);
        trepadores.remove(animal);
        corredores.remove(animal);
        buceadores.remove(animal);
        System.out.println("Animal eliminado.");
        return true;
    }

    public void mostrarAnimales() {
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        for (Animal animal : animales) {
            animal.mostrarInformacion();
            System.out.println();
        }
    }

    public void mostrarPorTipo(String tipo) {
        boolean hay = false;
        for (Animal animal : animales) {
            if (animal.obtenerTipoAnimal().equalsIgnoreCase(tipo)) {
                System.out.println(animal.getId() + " - " + animal.getNombre());
                hay = true;
            }
        }
        if (!hay) {
            System.out.println("No hay animales de ese tipo.");
        }
    }

    public void mostrarVoladores() {
        if (voladores.isEmpty()) {
            System.out.println("No hay animales voladores.");
            return;
        }
        for (Volador volador : voladores) {
            Animal animal = (Animal) volador;
            System.out.println(animal.getId() + " - " + animal.getNombre());
        }
    }

    public void mostrarNadadores() {
        if (nadadores.isEmpty()) {
            System.out.println("No hay animales nadadores.");
            return;
        }
        for (Nadador nadador : nadadores) {
            Animal animal = (Animal) nadador;
            System.out.println(animal.getId() + " - " + animal.getNombre());
        }
    }

    public void mostrarCaminantes() {
        if (caminantes.isEmpty()) {
            System.out.println("No hay animales caminantes.");
            return;
        }
        for (Caminante caminante : caminantes) {
            Animal animal = (Animal) caminante;
            System.out.println(animal.getId() + " - " + animal.getNombre());
        }
    }

    public void mostrarTrepadores() {
        if (trepadores.isEmpty()) {
            System.out.println("No hay animales trepadores.");
            return;
        }
        for (Trepador trepador : trepadores) {
            Animal animal = (Animal) trepador;
            System.out.println(animal.getId() + " - " + animal.getNombre());
        }
    }

    public void mostrarCorredores() {
        if (corredores.isEmpty()) {
            System.out.println("No hay animales corredores.");
            return;
        }
        for (Corredor corredor : corredores) {
            Animal animal = (Animal) corredor;
            System.out.println(animal.getId() + " - " + animal.getNombre());
        }
    }

    public void mostrarBuceadores() {
        if (buceadores.isEmpty()) {
            System.out.println("No hay animales buceadores.");
            return;
        }
        for (Buceador buceador : buceadores) {
            Animal animal = (Animal) buceador;
            System.out.println(animal.getId() + " - " + animal.getNombre());
        }
    }

    public int contarCapacidades(Animal animal) {
        int total = 0;
        if (animal instanceof Volador) {
            total++;
        }
        if (animal instanceof Nadador) {
            total++;
        }
        if (animal instanceof Caminante) {
            total++;
        }
        if (animal instanceof Trepador) {
            total++;
        }
        if (animal instanceof Corredor) {
            total++;
        }
        if (animal instanceof Buceador) {
            total++;
        }
        return total;
    }

    public void mostrarVariasCapacidades() {
        boolean hay = false;
        for (Animal animal : animales) {
            int total = contarCapacidades(animal);
            if (total >= 2) {
                System.out.println(animal.getId() + " - " + animal.getNombre() + " - capacidades: " + total);
                hay = true;
            }
        }
        if (!hay) {
            System.out.println("No hay animales con varias capacidades.");
        }
    }

    public int contarTipo(String tipo) {
        int total = 0;
        for (Animal animal : animales) {
            if (animal.obtenerTipoAnimal().equalsIgnoreCase(tipo)) {
                total++;
            }
        }
        return total;
    }

    public void mostrarEstadisticas() {
        int total = animales.size();
        System.out.println("Total de animales: " + total);
        System.out.println("Por tipo:");
        System.out.println("Mamiferos: " + contarTipo("Mamifero"));
        System.out.println("Aves: " + contarTipo("Ave"));
        System.out.println("Reptiles: " + contarTipo("Reptil"));
        System.out.println("Peces: " + contarTipo("Pez"));
        System.out.println("Invertebrados: " + contarTipo("Invertebrado"));
        System.out.println("Por capacidad:");
        System.out.println("Voladores: " + voladores.size());
        System.out.println("Nadadores: " + nadadores.size());
        System.out.println("Caminantes: " + caminantes.size());
        System.out.println("Trepadores: " + trepadores.size());
        System.out.println("Corredores: " + corredores.size());
        System.out.println("Buceadores: " + buceadores.size());
        int una = 0;
        int dos = 0;
        int tres = 0;
        for (Animal animal : animales) {
            int totalCapacidades = contarCapacidades(animal);
            if (totalCapacidades == 1) {
                una++;
            } else if (totalCapacidades == 2) {
                dos++;
            } else if (totalCapacidades >= 3) {
                tres++;
            }
        }
        System.out.println("Animales con una capacidad: " + una);
        System.out.println("Animales con dos capacidades: " + dos);
        System.out.println("Animales con tres o mas capacidades: " + tres);
        if (total == 0) {
            System.out.println("No hay animales para calcular promedios.");
            return;
        }
        double sumaEdad = 0;
        double sumaPeso = 0;
        double sumaEnergia = 0;
        int totalAlimentaciones = 0;
        int pocaEnergia = 0;
        Animal mayorPeso = animales.get(0);
        Animal mayorEdad = animales.get(0);
        for (Animal animal : animales) {
            sumaEdad = sumaEdad + animal.getEdad();
            sumaPeso = sumaPeso + animal.getPeso();
            sumaEnergia = sumaEnergia + animal.getEnergia();
            totalAlimentaciones = totalAlimentaciones + animal.getCantidadAlimentos();
            if (animal.getEnergia() < 20) {
                pocaEnergia++;
            }
            if (animal.getPeso() > mayorPeso.getPeso()) {
                mayorPeso = animal;
            }
            if (animal.getEdad() > mayorEdad.getEdad()) {
                mayorEdad = animal;
            }
        }
        System.out.println("Promedio de edad: " + String.format("%.2f", sumaEdad / total));
        System.out.println("Promedio de peso: " + String.format("%.2f", sumaPeso / total));
        System.out.println("Promedio de energia: " + String.format("%.2f", sumaEnergia / total));
        System.out.println("Animal de mayor peso: " + mayorPeso.getNombre() + " (" + mayorPeso.getPeso() + " kg)");
        System.out.println("Animal de mayor edad: " + mayorEdad.getNombre() + " (" + mayorEdad.getEdad() + " anios)");
        System.out.println("Animales con energia menor a 20: " + pocaEnergia);
        for (Animal animal : animales) {
            if (animal.getEnergia() < 20) {
                System.out.println("  " + animal.getNombre() + " - energia: " + animal.getEnergia());
            }
        }
        System.out.println("Total de alimentaciones: " + totalAlimentaciones);
    }
}

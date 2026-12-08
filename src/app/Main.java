package app;

import contratos.Buceador;
import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;
import contratos.Trepador;
import contratos.Volador;
import java.util.ArrayList;
import java.util.Scanner;
import modelo.Aguila;
import modelo.Animal;
import modelo.Avestruz;
import modelo.Caballo;
import modelo.Cisne;
import modelo.Cocodrilo;
import modelo.Delfin;
import modelo.Elefante;
import modelo.Flamenco;
import modelo.Foca;
import modelo.Ganso;
import modelo.Guepardo;
import modelo.Hipopotamo;
import modelo.Iguana;
import modelo.Jaguar;
import modelo.Koala;
import modelo.Loro;
import modelo.Mono;
import modelo.Murcielago;
import modelo.Nutria;
import modelo.Orca;
import modelo.Pato;
import modelo.Pelicano;
import modelo.Perro;
import modelo.Pinguino;
import modelo.Pulpo;
import modelo.Tiburon;
import modelo.TortugaTerrestre;
import servicios.ParqueFauna;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static ParqueFauna parque = new ParqueFauna();

    public static void main(String[] args) {
        int opcion = -1;
        while (opcion != 0) {
            mostrarMenu();
            opcion = leerOpcion();
            switch (opcion) {
                case 1:
                    registrarAnimal();
                    break;
                case 2:
                    parque.mostrarAnimales();
                    break;
                case 3:
                    buscarPorId();
                    break;
                case 4:
                    buscarPorNombre();
                    break;
                case 5:
                    modificarAnimal();
                    break;
                case 6:
                    eliminarAnimal();
                    break;
                case 7:
                    escucharSonidos();
                    break;
                case 8:
                    clasificarPorTipo();
                    break;
                case 9:
                    clasificarPorCapacidad();
                    break;
                case 10:
                    ejecutarActividad();
                    break;
                case 11:
                    alimentarAnimal();
                    break;
                case 12:
                    descansarAnimal();
                    break;
                case 13:
                    duplicarAnimal();
                    break;
                case 14:
                    parque.mostrarVariasCapacidades();
                    break;
                case 15:
                    parque.mostrarEstadisticas();
                    break;
                case 0:
                    System.out.println("Saliendo del programa.");
                    break;
                default:
                    System.out.println("Opcion invalida.");
                    break;
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("PARQUE FAUNA");
        System.out.println("1. Registrar animal");
        System.out.println("2. Mostrar todos los animales");
        System.out.println("3. Buscar animal por ID");
        System.out.println("4. Buscar animal por nombre");
        System.out.println("5. Modificar informacion de un animal");
        System.out.println("6. Eliminar animal");
        System.out.println("7. Escuchar sonidos");
        System.out.println("8. Clasificar animales por tipo");
        System.out.println("9. Clasificar animales por capacidad");
        System.out.println("10. Ejecutar actividad de un animal");
        System.out.println("11. Alimentar animal");
        System.out.println("12. Permitir descansar a un animal");
        System.out.println("13. Duplicar animal");
        System.out.println("14. Mostrar animales con varias capacidades");
        System.out.println("15. Mostrar estadisticas");
        System.out.println("0. Salir");
    }

    private static void registrarAnimal() {
        System.out.println("Tipos de animal:");
        System.out.println("1. Pato");
        System.out.println("2. Aguila");
        System.out.println("3. Pinguino");
        System.out.println("4. Tortuga terrestre");
        System.out.println("5. Delfin");
        System.out.println("6. Ganso");
        System.out.println("7. Cisne");
        System.out.println("8. Foca");
        System.out.println("9. Elefante");
        System.out.println("10. Murcielago");
        System.out.println("11. Avestruz");
        System.out.println("12. Tiburon");
        System.out.println("13. Cocodrilo");
        System.out.println("14. Hipopotamo");
        System.out.println("15. Flamenco");
        System.out.println("16. Perro");
        System.out.println("17. Orca");
        System.out.println("18. Pelicano");
        System.out.println("19. Caballo");
        System.out.println("20. Loro");
        System.out.println("21. Iguana");
        System.out.println("22. Mono");
        System.out.println("23. Jaguar");
        System.out.println("24. Guepardo");
        System.out.println("25. Koala");
        System.out.println("26. Nutria");
        System.out.println("27. Pulpo");
        int tipo = leerEntero("Elija el tipo: ");
        int id = leerEntero("ID (0 para automatico): ");
        if (id == 0) {
            id = parque.nuevoId();
        }
        String nombre = leerTexto("Nombre: ");
        int edad = leerEntero("Edad: ");
        double peso = leerDouble("Peso: ");
        int energia = leerEntero("Energia: ");
        String habitat = leerTexto("Habitat: ");
        Animal animal = null;
        try {
            switch (tipo) {
                case 1:
                    animal = new Pato(id, nombre, edad, peso, energia, habitat, 0, leerDouble("Envergadura de alas: "));
                    break;
                case 2:
                    animal = new Aguila(id, nombre, edad, peso, energia, habitat, 0, leerDouble("Envergadura de alas: "));
                    break;
                case 3:
                    animal = new Pinguino(id, nombre, edad, peso, energia, habitat, 0, leerDouble("Envergadura de alas: "));
                    break;
                case 4:
                    animal = new TortugaTerrestre(id, nombre, edad, peso, energia, habitat, 0, leerDouble("Temperatura corporal: "));
                    break;
                case 5:
                    animal = new Delfin(id, nombre, edad, peso, energia, habitat, 0, leerTexto("Tipo de pelaje: "));
                    break;
                case 6:
                    animal = new Ganso(id, nombre, edad, peso, energia, habitat, 0, leerDouble("Envergadura de alas: "));
                    break;
                case 7:
                    animal = new Cisne(id, nombre, edad, peso, energia, habitat, 0, leerDouble("Envergadura de alas: "));
                    break;
                case 8:
                    animal = new Foca(id, nombre, edad, peso, energia, habitat, 0, leerTexto("Tipo de pelaje: "));
                    break;
                case 9:
                    animal = new Elefante(id, nombre, edad, peso, energia, habitat, 0, leerTexto("Tipo de pelaje: "));
                    break;
                case 10:
                    animal = new Murcielago(id, nombre, edad, peso, energia, habitat, 0, leerTexto("Tipo de pelaje: "));
                    break;
                case 11:
                    animal = new Avestruz(id, nombre, edad, peso, energia, habitat, 0, leerDouble("Envergadura de alas: "));
                    break;
                case 12:
                    animal = new Tiburon(id, nombre, edad, peso, energia, habitat, 0, leerTexto("Tipo de agua: "));
                    break;
                case 13:
                    animal = new Cocodrilo(id, nombre, edad, peso, energia, habitat, 0, leerDouble("Temperatura corporal: "));
                    break;
                case 14:
                    animal = new Hipopotamo(id, nombre, edad, peso, energia, habitat, 0, leerTexto("Tipo de pelaje: "));
                    break;
                case 15:
                    animal = new Flamenco(id, nombre, edad, peso, energia, habitat, 0, leerDouble("Envergadura de alas: "));
                    break;
                case 16:
                    animal = new Perro(id, nombre, edad, peso, energia, habitat, 0, leerTexto("Tipo de pelaje: "));
                    break;
                case 17:
                    animal = new Orca(id, nombre, edad, peso, energia, habitat, 0, leerTexto("Tipo de pelaje: "));
                    break;
                case 18:
                    animal = new Pelicano(id, nombre, edad, peso, energia, habitat, 0, leerDouble("Envergadura de alas: "));
                    break;
                case 19:
                    animal = new Caballo(id, nombre, edad, peso, energia, habitat, 0, leerTexto("Tipo de pelaje: "));
                    break;
                case 20:
                    animal = new Loro(id, nombre, edad, peso, energia, habitat, 0, leerDouble("Envergadura de alas: "));
                    break;
                case 21:
                    animal = new Iguana(id, nombre, edad, peso, energia, habitat, 0, leerDouble("Temperatura corporal: "));
                    break;
                case 22:
                    animal = new Mono(id, nombre, edad, peso, energia, habitat, 0, leerTexto("Tipo de pelaje: "));
                    break;
                case 23:
                    animal = new Jaguar(id, nombre, edad, peso, energia, habitat, 0, leerTexto("Tipo de pelaje: "));
                    break;
                case 24:
                    animal = new Guepardo(id, nombre, edad, peso, energia, habitat, 0, leerTexto("Tipo de pelaje: "));
                    break;
                case 25:
                    animal = new Koala(id, nombre, edad, peso, energia, habitat, 0, leerTexto("Tipo de pelaje: "));
                    break;
                case 26:
                    animal = new Nutria(id, nombre, edad, peso, energia, habitat, 0, leerTexto("Tipo de pelaje: "));
                    break;
                case 27:
                    animal = new Pulpo(id, nombre, edad, peso, energia, habitat, 0, leerEntero("Numero de tentaculos: "));
                    break;
                default:
                    System.out.println("Tipo invalido.");
                    return;
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }
        parque.registrar(animal);
    }

    private static void buscarPorId() {
        int id = leerEntero("ID: ");
        Animal animal = parque.buscarPorId(id);
        if (animal == null) {
            System.out.println("No existe un animal con ese ID.");
            return;
        }
        animal.mostrarInformacion();
    }

    private static void buscarPorNombre() {
        String nombre = leerTexto("Nombre: ");
        ArrayList<Animal> encontrados = parque.buscarPorNombre(nombre);
        if (encontrados.isEmpty()) {
            System.out.println("No se encontro ningun animal con ese nombre.");
            return;
        }
        for (Animal animal : encontrados) {
            animal.mostrarInformacion();
            System.out.println();
        }
    }

    private static void modificarAnimal() {
        int id = leerEntero("ID: ");
        Animal animal = parque.buscarPorId(id);
        if (animal == null) {
            System.out.println("No existe un animal con ese ID.");
            return;
        }
        animal.mostrarInformacion();
        String nombre = leerTexto("Nuevo nombre: ");
        int edad = leerEntero("Nueva edad: ");
        double peso = leerDouble("Nuevo peso: ");
        int energia = leerEntero("Nueva energia: ");
        String habitat = leerTexto("Nuevo habitat: ");
        try {
            animal.setNombre(nombre);
            animal.setEdad(edad);
            animal.setPeso(peso);
            animal.setEnergia(energia);
            animal.setHabitat(habitat);
            System.out.println("Datos actualizados.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void eliminarAnimal() {
        int id = leerEntero("ID: ");
        parque.eliminar(id);
    }

    private static void escucharSonidos() {
        if (parque.getAnimales().isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        for (Animal animal : parque.getAnimales()) {
            animal.emitirSonido();
        }
    }

    private static void clasificarPorTipo() {
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("1. Mamiferos");
            System.out.println("2. Aves");
            System.out.println("3. Reptiles");
            System.out.println("4. Peces");
            System.out.println("5. Invertebrados");
            System.out.println("0. Regresar");
            opcion = leerOpcion();
            switch (opcion) {
                case 1:
                    parque.mostrarPorTipo("Mamifero");
                    break;
                case 2:
                    parque.mostrarPorTipo("Ave");
                    break;
                case 3:
                    parque.mostrarPorTipo("Reptil");
                    break;
                case 4:
                    parque.mostrarPorTipo("Pez");
                    break;
                case 5:
                    parque.mostrarPorTipo("Invertebrado");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion invalida.");
                    break;
            }
        }
    }

    private static void clasificarPorCapacidad() {
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("1. Voladores");
            System.out.println("2. Nadadores");
            System.out.println("3. Caminantes");
            System.out.println("4. Trepadores");
            System.out.println("5. Corredores");
            System.out.println("6. Buceadores");
            System.out.println("0. Regresar");
            opcion = leerOpcion();
            switch (opcion) {
                case 1:
                    parque.mostrarVoladores();
                    break;
                case 2:
                    parque.mostrarNadadores();
                    break;
                case 3:
                    parque.mostrarCaminantes();
                    break;
                case 4:
                    parque.mostrarTrepadores();
                    break;
                case 5:
                    parque.mostrarCorredores();
                    break;
                case 6:
                    parque.mostrarBuceadores();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion invalida.");
                    break;
            }
        }
    }

    private static void ejecutarActividad() {
        int id = leerEntero("ID del animal: ");
        Animal animal = parque.buscarPorId(id);
        if (animal == null) {
            System.out.println("No existe un animal con ese ID.");
            return;
        }
        System.out.println("1. Volar");
        System.out.println("2. Nadar");
        System.out.println("3. Caminar");
        System.out.println("4. Trepar");
        System.out.println("5. Correr");
        System.out.println("6. Bucear");
        System.out.println("0. Regresar");
        int opcion = leerOpcion();
        if (opcion == 0) {
            return;
        }
        if (opcion == 1) {
            if (animal instanceof Volador) {
                ((Volador) animal).volar();
            } else {
                System.out.println("Capacidad no soportada.");
            }
        } else if (opcion == 2) {
            if (animal instanceof Nadador) {
                ((Nadador) animal).nadar();
            } else {
                System.out.println("Capacidad no soportada.");
            }
        } else if (opcion == 3) {
            if (animal instanceof Caminante) {
                ((Caminante) animal).caminar();
            } else {
                System.out.println("Capacidad no soportada.");
            }
        } else if (opcion == 4) {
            if (animal instanceof Trepador) {
                ((Trepador) animal).trepar();
            } else {
                System.out.println("Capacidad no soportada.");
            }
        } else if (opcion == 5) {
            if (animal instanceof Corredor) {
                ((Corredor) animal).correr();
            } else {
                System.out.println("Capacidad no soportada.");
            }
        } else if (opcion == 6) {
            if (animal instanceof Buceador) {
                ((Buceador) animal).bucear();
            } else {
                System.out.println("Capacidad no soportada.");
            }
        } else {
            System.out.println("Opcion invalida.");
        }
    }

    private static void alimentarAnimal() {
        int id = leerEntero("ID: ");
        Animal animal = parque.buscarPorId(id);
        if (animal == null) {
            System.out.println("No existe un animal con ese ID.");
            return;
        }
        int cantidad = leerEntero("Cantidad de alimento (0 para alimentar normal): ");
        if (cantidad == 0) {
            animal.alimentar();
        } else {
            animal.alimentar(cantidad);
        }
    }

    private static void descansarAnimal() {
        int id = leerEntero("ID: ");
        Animal animal = parque.buscarPorId(id);
        if (animal == null) {
            System.out.println("No existe un animal con ese ID.");
            return;
        }
        int minutos = leerEntero("Minutos (0 para descanso normal): ");
        if (minutos == 0) {
            animal.descansar();
        } else {
            animal.descansar(minutos);
        }
    }

    private static void duplicarAnimal() {
        int id = leerEntero("ID: ");
        Animal original = parque.buscarPorId(id);
        if (original == null) {
            System.out.println("No existe un animal con ese ID.");
            return;
        }
        Animal copia = original.copia();
        copia.setId(parque.nuevoId());
        if (parque.registrar(copia)) {
            System.out.println("Se duplico el animal. Nuevo ID: " + copia.getId());
        }
    }

    private static int leerOpcion() {
        System.out.print("Opcion: ");
        String texto = sc.nextLine().trim();
        try {
            return Integer.parseInt(texto);
        } catch (Exception e) {
            return -1;
        }
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = sc.nextLine().trim();
            try {
                return Integer.parseInt(texto);
            } catch (Exception e) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = sc.nextLine().trim();
            try {
                return Double.parseDouble(texto);
            } catch (Exception e) {
                System.out.println("Ingrese un numero valido.");
            }
        }
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }
}

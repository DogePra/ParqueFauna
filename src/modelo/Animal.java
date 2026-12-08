package modelo;

public abstract class Animal {
    private int id;
    private String nombre;
    private int edad;
    private double peso;
    private int energia;
    private String habitat;
    private int cantidadAlimentos;

    public Animal(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        setId(id);
        setNombre(nombre);
        setEdad(edad);
        setPeso(peso);
        setEnergia(energia);
        setHabitat(habitat);
        setCantidadAlimentos(cantidadAlimentos);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El id debe ser positivo.");
        }
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        this.edad = edad;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor que cero.");
        }
        this.peso = peso;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        if (energia < 0 || energia > 100) {
            throw new IllegalArgumentException("La energia debe estar entre 0 y 100.");
        }
        this.energia = energia;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public int getCantidadAlimentos() {
        return cantidadAlimentos;
    }

    public void setCantidadAlimentos(int cantidadAlimentos) {
        if (cantidadAlimentos < 0) {
            throw new IllegalArgumentException("La cantidad de alimentos no puede ser negativa.");
        }
        this.cantidadAlimentos = cantidadAlimentos;
    }

    public abstract void emitirSonido();

    public abstract String obtenerTipoAnimal();

    public abstract Animal copia();

    public void mostrarInformacion() {
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " anios");
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Energia: " + energia);
        System.out.println("Habitat: " + habitat);
        System.out.println("Alimentaciones: " + cantidadAlimentos);
        System.out.println("Tipo: " + obtenerTipoAnimal());
    }

    public void descansar() {
        sumarEnergia(10);
        System.out.println(nombre + " descanso un momento.");
        System.out.println("Energia actual: " + energia);
    }

    public void descansar(int minutos) {
        if (minutos <= 0) {
            System.out.println("Los minutos deben ser mayores que cero.");
            return;
        }
        sumarEnergia(minutos);
        System.out.println(nombre + " descanso " + minutos + " minutos.");
        System.out.println("Energia actual: " + energia);
    }

    public void alimentar() {
        sumarEnergia(20);
        cantidadAlimentos = cantidadAlimentos + 1;
        System.out.println(nombre + " comio.");
        System.out.println("Energia actual: " + energia);
    }

    public void alimentar(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad de alimento debe ser mayor que cero.");
            return;
        }
        sumarEnergia(cantidad * 5);
        cantidadAlimentos = cantidadAlimentos + 1;
        System.out.println(nombre + " comio " + cantidad + " unidades de alimento.");
        System.out.println("Energia actual: " + energia);
    }

    private void sumarEnergia(int valor) {
        energia = energia + valor;
        if (energia > 100) {
            energia = 100;
        }
        if (energia < 0) {
            energia = 0;
        }
    }

    protected void gastarEnergia(int costo, String actividad, String gerundio) {
        if (energia < costo) {
            System.out.println(nombre + " no tiene energia suficiente para " + actividad + ".");
            return;
        }
        energia = energia - costo;
        System.out.println(nombre + " esta " + gerundio + ".");
        System.out.println("Energia restante: " + energia);
    }
}

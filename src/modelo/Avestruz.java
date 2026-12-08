package modelo;

import contratos.Caminante;
import contratos.Corredor;

public class Avestruz extends Ave implements Corredor, Caminante {
    public Avestruz(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " resopla.");
    }

    @Override
    public Avestruz copia() {
        return new Avestruz(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getEnvergaduraAlas());
    }

    @Override
    public void correr() {
        gastarEnergia(20, "correr", "corriendo");
    }

    @Override
    public void caminar() {
        gastarEnergia(5, "caminar", "caminando");
    }
}

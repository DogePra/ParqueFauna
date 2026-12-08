package modelo;

import contratos.Buceador;
import contratos.Nadador;

public class Pulpo extends Invertebrado implements Nadador, Buceador {
    public Pulpo(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, int numeroTentaculos) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, numeroTentaculos);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " no emite sonidos.");
    }

    @Override
    public Pulpo copia() {
        return new Pulpo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getNumeroTentaculos());
    }

    @Override
    public void nadar() {
        gastarEnergia(10, "nadar", "nadando");
    }

    @Override
    public void bucear() {
        gastarEnergia(18, "bucear", "buceando");
    }
}

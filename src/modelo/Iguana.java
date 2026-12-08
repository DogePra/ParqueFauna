package modelo;

import contratos.Caminante;
import contratos.Trepador;

public class Iguana extends Reptil implements Caminante, Trepador {
    public Iguana(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, temperaturaCorporal);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " resopla.");
    }

    @Override
    public Iguana copia() {
        return new Iguana(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTemperaturaCorporal());
    }

    @Override
    public void caminar() {
        gastarEnergia(5, "caminar", "caminando");
    }

    @Override
    public void trepar() {
        gastarEnergia(12, "trepar", "trepando");
    }
}

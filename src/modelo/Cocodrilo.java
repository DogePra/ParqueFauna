package modelo;

import contratos.Caminante;
import contratos.Nadador;

public class Cocodrilo extends Reptil implements Nadador, Caminante {
    public Cocodrilo(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, temperaturaCorporal);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " hace un sonido grave.");
    }

    @Override
    public Cocodrilo copia() {
        return new Cocodrilo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTemperaturaCorporal());
    }

    @Override
    public void nadar() {
        gastarEnergia(10, "nadar", "nadando");
    }

    @Override
    public void caminar() {
        gastarEnergia(5, "caminar", "caminando");
    }
}

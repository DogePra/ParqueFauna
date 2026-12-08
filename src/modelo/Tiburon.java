package modelo;

import contratos.Buceador;
import contratos.Nadador;

public class Tiburon extends Pez implements Nadador, Buceador {
    public Tiburon(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoAgua) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoAgua);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " no emite sonidos.");
    }

    @Override
    public Tiburon copia() {
        return new Tiburon(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoAgua());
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

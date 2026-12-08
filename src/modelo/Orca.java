package modelo;

import contratos.Buceador;
import contratos.Nadador;

public class Orca extends Mamifero implements Nadador, Buceador {
    public Orca(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " emite silbidos.");
    }

    @Override
    public Orca copia() {
        return new Orca(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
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

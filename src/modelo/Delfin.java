package modelo;

import contratos.Buceador;
import contratos.Nadador;

public class Delfin extends Mamifero implements Nadador, Buceador {
    public Delfin(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " hace silbidos.");
    }

    @Override
    public Delfin copia() {
        return new Delfin(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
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

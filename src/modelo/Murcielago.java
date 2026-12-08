package modelo;

import contratos.Trepador;
import contratos.Volador;

public class Murcielago extends Mamifero implements Volador, Trepador {
    public Murcielago(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " hace un chillido.");
    }

    @Override
    public Murcielago copia() {
        return new Murcielago(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }

    @Override
    public void volar() {
        gastarEnergia(15, "volar", "volando");
    }

    @Override
    public void trepar() {
        gastarEnergia(12, "trepar", "trepando");
    }
}

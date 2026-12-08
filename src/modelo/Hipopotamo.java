package modelo;

import contratos.Caminante;
import contratos.Nadador;

public class Hipopotamo extends Mamifero implements Caminante, Nadador {
    public Hipopotamo(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " hace un sonido grave.");
    }

    @Override
    public Hipopotamo copia() {
        return new Hipopotamo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }

    @Override
    public void caminar() {
        gastarEnergia(5, "caminar", "caminando");
    }

    @Override
    public void nadar() {
        gastarEnergia(10, "nadar", "nadando");
    }
}

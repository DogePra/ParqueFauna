package modelo;

import contratos.Caminante;
import contratos.Trepador;

public class Koala extends Mamifero implements Trepador, Caminante {
    public Koala(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " hace un sonido grave.");
    }

    @Override
    public Koala copia() {
        return new Koala(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }

    @Override
    public void trepar() {
        gastarEnergia(12, "trepar", "trepando");
    }

    @Override
    public void caminar() {
        gastarEnergia(5, "caminar", "caminando");
    }
}

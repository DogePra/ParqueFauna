package modelo;

import contratos.Caminante;
import contratos.Nadador;

public class Elefante extends Mamifero implements Caminante, Nadador {
    public Elefante(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " barrita.");
    }

    @Override
    public Elefante copia() {
        return new Elefante(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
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

package modelo;

import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;
import contratos.Trepador;

public class Jaguar extends Mamifero implements Caminante, Corredor, Trepador, Nadador {
    public Jaguar(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " ruge.");
    }

    @Override
    public Jaguar copia() {
        return new Jaguar(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }

    @Override
    public void caminar() {
        gastarEnergia(5, "caminar", "caminando");
    }

    @Override
    public void correr() {
        gastarEnergia(20, "correr", "corriendo");
    }

    @Override
    public void trepar() {
        gastarEnergia(12, "trepar", "trepando");
    }

    @Override
    public void nadar() {
        gastarEnergia(10, "nadar", "nadando");
    }
}

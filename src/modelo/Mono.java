package modelo;

import contratos.Caminante;
import contratos.Corredor;
import contratos.Trepador;

public class Mono extends Mamifero implements Trepador, Caminante, Corredor {
    public Mono(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " grita.");
    }

    @Override
    public Mono copia() {
        return new Mono(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }

    @Override
    public void trepar() {
        gastarEnergia(12, "trepar", "trepando");
    }

    @Override
    public void caminar() {
        gastarEnergia(5, "caminar", "caminando");
    }

    @Override
    public void correr() {
        gastarEnergia(20, "correr", "corriendo");
    }
}

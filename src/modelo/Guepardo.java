package modelo;

import contratos.Caminante;
import contratos.Corredor;
import contratos.Trepador;

public class Guepardo extends Mamifero implements Corredor, Caminante, Trepador {
    public Guepardo(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " hace un sonido corto.");
    }

    @Override
    public Guepardo copia() {
        return new Guepardo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }

    @Override
    public void correr() {
        gastarEnergia(20, "correr", "corriendo");
    }

    @Override
    public void caminar() {
        gastarEnergia(5, "caminar", "caminando");
    }

    @Override
    public void trepar() {
        gastarEnergia(12, "trepar", "trepando");
    }
}

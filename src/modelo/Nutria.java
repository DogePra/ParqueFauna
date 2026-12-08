package modelo;

import contratos.Buceador;
import contratos.Caminante;
import contratos.Nadador;

public class Nutria extends Mamifero implements Nadador, Buceador, Caminante {
    public Nutria(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " chilla.");
    }

    @Override
    public Nutria copia() {
        return new Nutria(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }

    @Override
    public void nadar() {
        gastarEnergia(10, "nadar", "nadando");
    }

    @Override
    public void bucear() {
        gastarEnergia(18, "bucear", "buceando");
    }

    @Override
    public void caminar() {
        gastarEnergia(5, "caminar", "caminando");
    }
}

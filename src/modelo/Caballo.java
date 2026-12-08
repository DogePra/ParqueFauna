package modelo;

import contratos.Caminante;
import contratos.Corredor;

public class Caballo extends Mamifero implements Caminante, Corredor {
    public Caballo(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " relincha.");
    }

    @Override
    public Caballo copia() {
        return new Caballo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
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

package modelo;

import contratos.Caminante;
import contratos.Corredor;

public class Perro extends Mamifero implements Caminante, Corredor {
    public Perro(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " ladra.");
    }

    @Override
    public Perro copia() {
        return new Perro(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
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

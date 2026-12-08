package modelo;

import contratos.Caminante;
import contratos.Trepador;
import contratos.Volador;

public class Loro extends Ave implements Volador, Trepador, Caminante {
    public Loro(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " repite palabras.");
    }

    @Override
    public Loro copia() {
        return new Loro(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getEnvergaduraAlas());
    }

    @Override
    public void volar() {
        gastarEnergia(15, "volar", "volando");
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

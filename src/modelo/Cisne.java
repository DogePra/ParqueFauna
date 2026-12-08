package modelo;

import contratos.Caminante;
import contratos.Nadador;
import contratos.Volador;

public class Cisne extends Ave implements Volador, Nadador, Caminante {
    public Cisne(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " hace un sonido suave.");
    }

    @Override
    public Cisne copia() {
        return new Cisne(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getEnvergaduraAlas());
    }

    @Override
    public void volar() {
        gastarEnergia(15, "volar", "volando");
    }

    @Override
    public void nadar() {
        gastarEnergia(10, "nadar", "nadando");
    }

    @Override
    public void caminar() {
        gastarEnergia(5, "caminar", "caminando");
    }
}

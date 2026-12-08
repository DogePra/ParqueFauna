package modelo;

import contratos.Caminante;
import contratos.Volador;

public class Aguila extends Ave implements Volador, Caminante {
    public Aguila(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " hace un chillido.");
    }

    @Override
    public Aguila copia() {
        return new Aguila(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getEnvergaduraAlas());
    }

    @Override
    public void volar() {
        gastarEnergia(15, "volar", "volando");
    }

    @Override
    public void caminar() {
        gastarEnergia(5, "caminar", "caminando");
    }
}

package modelo;

public abstract class Pez extends Animal {
    private String tipoAgua;

    public Pez(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoAgua) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos);
        setTipoAgua(tipoAgua);
    }

    public String getTipoAgua() {
        return tipoAgua;
    }

    public void setTipoAgua(String tipoAgua) {
        if (tipoAgua == null || tipoAgua.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de agua no puede estar vacio.");
        }
        this.tipoAgua = tipoAgua;
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Pez";
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo de agua: " + tipoAgua);
    }
}

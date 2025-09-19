package model;

public class Pez extends Animal{

    public Pez(String nombre, String identificacion) {
        super(nombre, identificacion);
    }

    public void hacerSonido() {
        System.out.println("gluglu");
    }
}


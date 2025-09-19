package model;

public class Gato extends Animal {
    public Gato(String nombre, String identificacion) {
        super(nombre, identificacion);
    }

    public void hacerSonido() {
        System.out.println("Miau");

    }
}

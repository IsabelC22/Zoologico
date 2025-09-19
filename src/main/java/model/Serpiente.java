package model;

public class Serpiente extends Animal{

    public Serpiente(String nombre, String identificacion) {
        super(nombre, identificacion);
    }

    public void hacerSonido() {
        System.out.println("sSSSS");
    }
}


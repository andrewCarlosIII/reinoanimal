package es.cifpcarlosiii.ed1damdist.tarea4;
//declaro la variable mamifero
public class Mamifero extends Animal {
    // metodo reescrito de la clase principal animal
    @Override
    void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }

    // metodo reescrito de la clase principal animal

    @Override
    void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.getNombre());
    }
}

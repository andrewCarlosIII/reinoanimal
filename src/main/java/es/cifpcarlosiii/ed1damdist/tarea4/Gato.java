/**
 * Esta clase crea un animal de tipo gato que hereda de la clase mamifero una serie de metodos como dormir y relacionar y los reescribe para darle los valores del animal Gato y añade el metodo maullar
 * @Andrés Miguel Martínez
 * Versión 1.0
 */


package es.cifpcarlosiii.ed1damdist.tarea4;
// Declaración de la clase gato que hereda de la clase mamifero sus atributos
public class Gato extends Mamifero {

    public int pelos;
// metodo reescrito de la clase principal animal
    @Override
    void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }

    void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    // metodo reescrito de la clase principal animal
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.getNombre());
    }

}

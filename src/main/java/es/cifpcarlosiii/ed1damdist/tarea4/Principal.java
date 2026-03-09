/**
 *
 */
package es.cifpcarlosiii.ed1damdist.tarea4;
//Se crea la clase principal
public class Principal {
//creo el constructor vacio
    public Principal() {
    }

    public static void main(String[] args) {

/*
Esquema de clases de reino-animal        
                  Animal
                    |
                    |
                Mamifero
                /       \
               /         \        
          Perro          Gato
*/

// se crean los objetos
        Animal animal = new Animal();

        Mamifero mamifero = new Mamifero();

        Perro toby = new Perro();
        Gato isidoro = new Gato();
        //Modifico el atributo gato
        isidoro.pelos = 4;
//Una variable apunto la variable animal al objeto isidoro
        animal = isidoro;

        Gato g;
        g = (Gato) animal;
        System.out.println("pelos de gato: " + g.pelos);
//creo el array animales
        Animal array[] = new Animal[4];
//Guardo dentro del array los distingos objetos
        array[0] = animal;
        array[1] = mamifero;
        array[2] = toby;
        array[3] = isidoro;
//Recorro el array con
        for (int i = 0; i < array.length; i++) {
            //en caso de que sea un perro el objeto saco el siguiente mensaje
            if (array[i] instanceof Perro) {
                System.out.println("El objeto " + i + " es un perro");

                Perro p = (Perro) array[i];
                p.ladrar();
            }
// y si es un gato sacaría el siguiente mensaje
            if (array[i] instanceof Gato) {
                System.out.println("El objeto " + i + " es un gato");

                Gato anigato = (Gato) array[i];
                anigato.maullar();
            }
        }

    }
}

/**
 * La clase perro crea el objeto perro que hereda todos los metodos de la clase general Mamifero y reescribe los metodos dormir, relacionar y ademas añade los metodos dormir, ladrar y gruñir que son caracteristicos de el objeto perro
 * @Andrés Miguel Martínez
 * @Versión 1.0
 */

package es.cifpcarlosiii.ed1damdist.tarea4;

public class Perro extends Mamifero {
    // metodo reescrito de la clase principal animal
    @Override
    void dormir() {
        System.out.println("El perro debe dormir en funcion del ejericio que realiza");
    }

    void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }
    // metodo reescrito de la clase principal animal

    /**
     * Este metodo reescribe el metodo void relacionar y el parametro Animal p
     * @param p obtiene el nombre del objeto perro
     * @return devuelve el metodo convertido a cadena de texto
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.getNombre());
    }
    // metodo reescrito de la clase principal animal
    @Override
    public String toString() {
        return "Perro{" +
                "nombre='" + getNombre() + '\'' +
                '}';
    }

    String ToString() {
        return this.getNombre();
    }

}

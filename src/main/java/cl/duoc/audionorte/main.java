package cl.duoc.audionorte;

import cl.duoc.audionorte.modelo.Artista;
import cl.duoc.audionorte.modelo.Mezcla;

public class main {
    public static void main(String[] args){
        Mezcla mezcla = new Mezcla("AUD-9999", "RELANZAMIENTO", 10, new Artista("ENT-2000", "Franco", "Franco@gamil.com"), "Voz", "Digital");

        System.out.println(mezcla.calcularValor());



    }
}

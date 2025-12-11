package org.example;

public class Main {
    public static void main(String[] args) {
      Lutador l[] = new Lutador[4];
        l[0] = new Lutador("Julia", "Brasil", 18, 1.65, 53, 100, 3, 1);
        l[1] = new Lutador ("Vinicius", "Brasil", 17, 1.83, 76, 3, 100, 1);
        l[2] = new Lutador("Lais Vaca", "India tomando mijo de indianos fedidos de pé preto", 17, 1.65, 66, 4,100,1);
        l[3] = new Lutador("Jhulia Cachorra", "Coreia do Norte comendo cachorro e se ajoelhando p rainha julia", 17, 1.6, 53, 3, 10, 1 );
/*
        l[0].ganharLuta();
        l[3].perderLuta();
       // [3].empatar();
        l[3].apresentar();
        l[3].status();
        l[3].apresentar();


        Lutador l2 = new Lutador("Lais Vaca", "India tomando mijo de indianos fedidos de pé preto", 17, 1.65, 53, 1,10000000,11);
        Lutador l3 = new Lutador("Jhulia Cachorra", "Coreia do Norte comendo cachorro e se ajoelhando p rainha julia", 17, 1.56, 1000, 0, 1000000, 11 );

 */
        Luta ufc = new Luta();
        ufc.marcarLuta(l[2],l[3]);
        ufc.Lutar();
        l[2].status();
        l[3].status();
    }
}
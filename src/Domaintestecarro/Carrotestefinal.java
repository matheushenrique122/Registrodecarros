package Domaintestecarro;

import Metadocarro.Carroregistro;

public class Carrotestefinal {
    public static void main(String[] args) {
        Carroregistro.exbirResultado();

        Carroregistro carroregistro1 = new Carroregistro("ABC - 1234", 12, "fox");
        System.out.println(" Fox entros as 12 ");

        Carroregistro carroregistro2 = new Carroregistro("ADF - 4325", 10, "Palio");
        System.out.println(" Palio entrou as 10 ");

        Carroregistro.exbirResultado();

        carroregistro1.registrarSaida(15);
        carroregistro2.registrarSaida(13);

        Carroregistro.exbirResultado();
    }
}
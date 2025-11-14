package com.itacademija.three;

 public class DecimalDemo   {

    public static void main(String[] args) {

        // u Javi imamo 2 primitivna tipa za decimalne brojeve
        // float -> 32 bita
        // double -> 64 bita (DEFAULT)

        float floatNumber = (float) 10.3;      // LOŠIJI NAČIN
        float floatNumber3 = 10.3F;            // BOLJI NAČIN

        double doubleNumber = 10.3;

        /*
         * Nikada nemojte koristiti double i float za finansijske ili neke proračune
         * koji zahtijevaju decimalnu preciznost
         * <p>
         *    BigDecimal->preciznost
         */
         double number1 =0.1;
         double number2 =0.2;
         double suma =number1 + number2;
         //suma = Math.round(suma*100.0)/100.0;

        System.out.println("Da li je suma 0.3 ? Odgovor : " + (suma == 0.3));
        System.out.println("Suma je" + suma);


        double broj1 = 0.3;
        double broj2 = 0.2;
        double zbir = broj1 + broj2;

        System.out.println("Da li je zbir = 0.5 ? Odgovor : " + (zbir == 0.5));
        System.out.println("Zbir =" + zbir);
    }
}
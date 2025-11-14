package com.itacademija.three;

 public class IntegerDemo{
     public static void main(String[] args) {
        byte byteBroj = 127;

        short short_Number = 32767;

        int number = 23; //DEFAULT

        //32 -> 16 bitni
        //step 1 : number je vrijednost 32 bitna
        //step 2 : ne smijem kaze ubacit u 16bitni prostor.. dok neko ne preuzme odgovornost za onih 16 bita koje moram otkinut
        //step 3 : ubaciti vrijednost
        short shortNumber1 = (short) number;//EKSPLICITNA KONVERZIJA

        int number2 = shortNumber1;//AUTOMATSKA KONVERZIJA

        //1.VRIJEDNOST=32bitni zapis u kojem se nalazi "32"
        //2.konvertovat u 64bitni zapis -> 32 + 32 bita(ove dodatne bite samo stavi nule)
        //3.ubaciti vrijednost
        long longNumber = 23L;

    }
}

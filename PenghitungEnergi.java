package com.energi;
import java.util.Scanner;

public class PenghitungEnergi {
    public static void main(String[] args) {
        final float g = 10;
        float Ep, Ek, Em, m, v, h;
        Scanner input = new Scanner(System.in);
        System.out.print("Massa = ");
        m = input.nextFloat();
        System.out.print("Kecepatan = ");
        v = input.nextFloat();
        System.out.print("Ketinggian = ");
        h = input.nextFloat();
        input.close();

        Ep = m*g*h;
        Ek = 1f/2f*m*(v*v);
        Em = Ep + Ek;
        System.out.println("Energi potensial = "+Ep);
        System.out.println("Energi kinetik = "+Ek);
        System.out.println("Energi mekanik = "+Em);
    }
}

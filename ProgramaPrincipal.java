package com.mycompany.mavenproject1;

public class ProgramaPrincipal {

    public static void main(String[] args) {
        //Ingeniero
        Ingeniero i1 = new Ingeniero();
        i1.ocupacion();

        //Electrico
        Electrica el1 = new Electrica("IE-2024-12-11-880201");
        el1.ocupacion();

        //Civil
        Civil c1 = new Civil("IC-2024-12-12-38918");
        c1.ocupacion();

        //Mecanica
        Mecanica m1 = new Mecanica("Ingenieria Mecanica ","092198002");
        m1.ocupacion();

        //Derecho
        Derecho d2 = new Derecho("Derecho","09820024");
        d2.ocupacion();

        //Arte
        Arte a3 = new Arte("Diseño grafico","192800821");
        a3.ocupacion();
    }
}
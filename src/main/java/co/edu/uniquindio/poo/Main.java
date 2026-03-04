package co.edu.uniquindio.poo;

import co.edu.uniquindio.poo.Model.Pedido;

public class Main {
    public static void main(String[] args) {
        Pedido p1 = new Pedido.Builder()
                .conPlatoPrincipal("Bandeja Paisa")
                .conEntrada("Empanadas")
                .conBebida("Jugo de lulo")
                .conPostre("Tres leches")
                .build();
        System.out.println(p1.toString());
        Pedido p2 = new Pedido.Builder()
                .conPlatoPrincipal("Sancocho")
                .conObservaciones("Sin cilantro")
                .build();
        System.out.println(p2.toString());
        Pedido p3 = new Pedido.Builder().conBebida("Agua").build();
    }
}
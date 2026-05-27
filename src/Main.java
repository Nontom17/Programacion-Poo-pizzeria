public class Main {
    public static void main(String[] args) {

     Pizza p1 = new Pizza("Pepperoni","Mediana",3000.0);
     Pizza p2 = new Pizza("Doble queso","Familiar",8000.0);
     Pizza p3 = new Pizza("Barbeque","individual",2000.0);
     p1.mostrarinformacion();

     pedido Pedido1 = new pedido("Tomas Namur");
     Pedido1.agregarpizza(p1);
     Pedido1.agregarpizza(p2);
     Pedido1.mostrarpedido();
        System.out.println("Total a pagar: "+Pedido1.calcularPedido());


    }
}
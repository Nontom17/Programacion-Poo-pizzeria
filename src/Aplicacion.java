import java.sql.SQLOutput;
import java.util.Scanner;

public class Aplicacion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese nombre del Cliente");
        String nombre = scanner.nextLine();
        pedido pedido = new pedido(nombre);

        int opcion;

        do {
            System.out.println("\n ---Menu---");
            System.out.println("1.Agregar Pizza");
            System.out.println("2.Mostrar Pedido");
            System.out.println("3.Ver total");
            System.out.println("4.Salir");
            opcion = Integer.parseInt(scanner.nextLine())

                    switch(opcion){
                        case 1:
                            System.out.println("Nombre Pizza: ");
                            String nombrePizza = scanner.nextLine();
                            System.out.println("Tamaño: ");
                            String tamanoPizza = scanner.nextLine();
                            System.out.println("Precio: ");
                            double precioPizza = Double.parseDouble(scanner.nextLine());
                            Pizza pizza = new Pizza(nombrePizza, tamanoPizza, precioPizza);
                            pedido.agregarpizza(pizza);
                            System.out.println("Pizza Agregada");
                            break;
                        case 2:
                            pedido.mostrarpedido();
                            break;
                        case 3:

                    }
        }while(opcion!=4);


    }
}

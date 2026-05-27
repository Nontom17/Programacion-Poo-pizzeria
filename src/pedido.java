import java.util.ArrayList;

public class pedido {
    private String nombreCliente;
    private ArrayList<Pizza> Pizzas;

    public pedido(String nombreCliente){
        this.nombreCliente = nombreCliente;
        this.Pizzas = new ArrayList<>();
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    //Metodo agregar pizza
    public void agregarpizza(Pizza pizza){
        Pizzas.add(pizza);
    }

    //Metodo mostrar pedido
    public void mostrarpedido(){
        System.out.println("===================================");
        System.out.println("Nombre Cliente: "+nombreCliente);
        System.out.println("Pedido:");
        for(int i = 0; i<Pizzas.size(); i++){
            Pizzas.get(i).mostrarinformacion();
        }
    }
    //Metodo calcular pedido
    public double calcularPedido(){
        double total = 0;
        for(int i = 0;i < Pizzas.size();i++){
            total = total + Pizzas.get(i).getPrecio();
        }
        return total;
    }


}

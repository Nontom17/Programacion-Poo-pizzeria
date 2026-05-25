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

    public void agregarpizza(Pizza pizza){
        Pizzas.add(pizza);
    }

    public void mostrarpedido(){
        System.out.println("Nombre Cliente: "+nombreCliente);
        for(int i = 0; i<Pizzas.size(); i++){
            Pizzas.get(i).mostrarinformacion();
        }
    }


}

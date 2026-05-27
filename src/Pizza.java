public class Pizza {

    //Atributos
    private String nombre;
    private String tamano;
    private double precio;

    //Contructor vacio


    public Pizza() {
    }

    //Constructor con todos los atributos
    public Pizza(String nombre, String tamano, double precio) {
        this.nombre = nombre;
        this.tamano = tamano;
        this.precio = precio;
    }

    //Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    //Metodo para mostrar informacion
    public void mostrarinformacion(){
        System.out.println("\nPizza: "+nombre);
        System.out.println("\nTamaño: "+tamano);
        System.out.println("\nprecio: "+precio);
        System.out.println("----------------------------");
    }

}

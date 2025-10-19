package elementosjava;

public class Venta
{//Inicia programa
    
    public static void main(String[] args)
    {//Inicia main
        
        //Declaracion de variables inicializadas
        //Una variable es el valor asignado en la memoria
        int codigo = 111;
        String nombreProducto = "Doritos";
        double precio = 15.50;
        int cantidad = 20;
        
        //Proceso: operacion de venta
        double venta = precio * cantidad;
        
        //Salida de datos       Concatenar significa unir
        System.out.println("\nPunto de Venta:"
                            + "\nCodigo Profducto: " + codigo
                            + "\nNombre del Producto: " + nombreProducto
                            + "\nPrecio del producto: " + precio
                            + "\nCantidad del producto: " + cantidad
                            + "\nVenta: " + venta);
        
    }//Termina main
    
}//Termina programa

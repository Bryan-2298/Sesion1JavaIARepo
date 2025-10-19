package elementosjava;
import java.util.Scanner;   //Para guardar valores en memoria identifica cuaquier tipo de dato
public class Nomina
{//Inicia programa
    
    public static void main(String[] args)
    {//inicia main
        
        //Declaracion de variables indefinidas (Esperan valor)
        String nombreTrabajador;
        int dias;
        float sueldoDiario;       
        //Realizar el objeto Scanner para almacenar cualquier valor
        Scanner entradaDato = new Scanner(System.in);        
        System.out.println("\nNomina Amador");
        System.out.println("\nCaptura nombre Empleado: ");
        nombreTrabajador = entradaDato.next();  //Almacena un nombre
        System.out.println("\nDias laborados: ");
        dias = entradaDato.nextInt();           //Almacena los dias en numero entero
        System.out.println("\nSueldo diario: ");
        sueldoDiario = entradaDato.nextFloat(); //Almacena sueldo diario en decimal
        
        //Realizar operacion sueldo total
        float sueldoTotal = dias * sueldoDiario;
        
        //Datos de salida
        System.out.println("NOMINA RECIBO"
                            + "\nNombre de trabajador: " + nombreTrabajador
                            + "\nDias trabajados: " + dias
                            + "\nSueldo diario: " + sueldoDiario
                            + "\nSUELDO TOTAL: " + sueldoTotal); 
    }//Termina main    
}//Termina programa

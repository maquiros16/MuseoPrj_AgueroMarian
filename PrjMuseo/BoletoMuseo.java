import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Representa cada boleto emitido por el museo. 
 * 
 * @author Marian Aguero Quiros  
 * @version 1.0
 */

public class BoletoMuseo
{
    /**
     * Precio del boleto.
     */
    private double precio;
    
    /**
     * Identificador unico asignado por cada boleto creado. 
     */
    private int numeroBoleto;
    
    /**
     * Fecha en la que es emtido el boleto. 
     */
    private String fechaEmision; 
    
    /**
     * Contador que registra cada boleto emitido. 
     */
    private static int contador = 0; 
    
    /**
    * Constructor de la clase.
    * 
    *@param precio precio del boleto que sera emitido
    */
    public BoletoMuseo(double precio){
        this.precio = precio; 
        contador++;
        this.numeroBoleto = contador; 
        this.fechaEmision = establecerFechaEmisionBoleto(); 
    }
    
    /**
    * Genera la fecha de emisión del boleto en el formato especificado.
    * 
    *@return fecha actual en la que es emitido el boleto
    */
    private String establecerFechaEmisionBoleto(){
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(f);
    }
    
    /**
    *Obtiene la cantidad de boletos emitidos.
    *
    *@return contador que registra la cantidad de boletos emitidos
    */
    public static int getContador(){
        return contador; 
    }
    
    /**
    *Obtiene el número asignado al boleto.
    *
    *@return numero asignado al boleto emitido
    */
    public int getNumeroBoleto(){
        return numeroBoleto;
    }
    
    /**
    *Obtiene el precio del boleto.
    *
    *@return precio del boleto emitido
    */
    public double getPrecio(){
        return precio; //NO SE ENCUENTRA EN EL DISEÑO 
    }
    
    /**
    *Devuelve una representación en texto del boleto.
    *
    *@return cadena que indica el numero, precio y fecha de emision del boleto emitido
    */
    public String toString(){
        String msg = "BoletoMuseo\n"; 
        msg += "Numero: "+numeroBoleto+"\n";
        msg += "Precio: "+precio + "\n";
        msg += "Fecha Emision: "+fechaEmision; 
        return msg; 
    }
}
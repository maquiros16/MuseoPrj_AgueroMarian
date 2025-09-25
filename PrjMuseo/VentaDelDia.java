
import java.time.LocalDate; 
import java.time.format.DateTimeFormatter; 
import java.util.ArrayList; 
import java.util.List;

/**
 * Representa el registro de las ventas realizadas durante el dia. 
 * 
 * @author Marian Aguero Quiros  
 * @version 1.0
 */

public class VentaDelDia
{
    /**
     * Fecha de la venta del boleto. 
     */
    private String fechaDeLaVenta; 
    
    /**
     * Lista de los boletos vendidos durante el dia. 
     */
    private List<BoletoMuseo>boletosVendidos; //ESTUDIAR 
    
    /**
    *Constructor de la clase.
    */
    public VentaDelDia(){
        fechaDeLaVenta = establecerFechaDeLaVenta();
        boletosVendidos = new ArrayList<>();
    }
    
    /**
    *Registra un boleto en la lista de ventas del día.
    *
    *@param boleto boleto a registrar en la venta
    */
    public void registrarVentaBoleto(BoletoMuseo boleto){
        boletosVendidos.add(boleto); //ESTUDIAR 
    }
    
    /**
    *Calcula el total de dinero generado por las ventas del día.
    *
    *@return total de ventas realizadas durante el dia 
    */
    public double calcularTotalVentaDelDia(){
        double total = 0.0;
        for (BoletoMuseo b : boletosVendidos){ //ESTUDIAR 
            total += b.getPrecio();
        }
        return total;
    }
    
    /**
    *Genera la fecha de la venta en el formato establecido.
    *
    *@return fecha en la que es realizada la venta 
    */
    private String establecerFechaDeLaVenta(){
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(f);
    }
    
    /**
    *Devuelve una representación en texto de la venta del día
    *
    *@return cadena que indica la cantidad de boletos vendidos, su detalle y el total de los mismos
    */
    public String toString(){
        String msg = "VentaDelDia\n";
        msg += " Cantidad de boletos: " + boletosVendidos.size() + "\n";
        msg += " Detalle:\n";
        for (BoletoMuseo b : boletosVendidos){
            msg += " - Boleto #" + b.getNumeroBoleto() + " | " + b.getPrecio() + "\n"; //ESTUDIAR 
        }
        msg += "Total: "+ calcularTotalVentaDelDia();
        return msg;
    }
}

/**
 * Representa el registro de cada persona y se le asigna posteriormente un boleto.
 * 
 * @author Marian Aguero Quiros  
 * @version 1.0
 */

public class Persona
{
    /**
     * Nombre de la persona a la que se le es asignado el boleto. 
     */
    private String nombre;
    
    /**
     * Identificador unico de la persona a la que se le es asignado el boleto. 
     */
    private String identificacion; 
    
    /**
     * Asignacion del boleto a la persona. 
     */
    private BoletoMuseo miBoleto; //ESTUDIAR 
    
    /**
    *Constructor de la clase que inicializa el nombre e identificación.
    *
    *@param nombre nombre de la persona a la que se le asignara el boleto
    *@param ident identificacion de la persona a la que le sera asignado el boleto 
    */
    public Persona(String nombre, String ident){
        this(nombre);
        identificacion = ident; 
    }
    
    /**
    *Constructor de la clase que inicializa solo el nombre.
    *
    *@param nombre nombre de la persona a la que se le asignara el boleto 
    */
    public Persona(String nombre){
        this.nombre = nombre;
    }
    
    /**
    *Asigna la identificación de la persona.
    *
    *@param pIdentificacion identificacion de la persona a la que le sera asignado el boleto
    */
    public void setIdentificacion(String pIdentificacion){
        identificacion = pIdentificacion;
    }
    
    /**
    *Asigna un boleto a la persona.
    *
    *@param pMiBoleto boleto que le es asigando a la persona
    */
    public void asignarBoleto(BoletoMuseo pMiBoleto){
        miBoleto = pMiBoleto;  //ESTUDIAR
    }
    
    /**
    *Consulta el número del boleto asignado a la persona.
    *
    *@return numero del boleto que le es asignado a la persona 
    */
    public int consultarMiNumeroDeBoleto(){
        return miBoleto.getNumeroBoleto(); 
    }
    
    /**
    *Devuelve una representación en texto de la persona.
    *
    *@return cadena que indica el nombre e identificacion de la persona, junto a su boleto asignado   */
    public String toString(){                         //ESTUDIAR
        String msg = "Persona\n";
        msg += "Nombre: "+nombre+"\n";
        msg += "Identificacion"+identificacion+"\n";
        if (miBoleto != null){
            msg += "Boleto Asignado: #"+miBoleto.getNumeroBoleto()+"\n";
        } else{
            msg += "Boleto Asignado: (ninguno)\n";
        }
        return msg;
    }
}
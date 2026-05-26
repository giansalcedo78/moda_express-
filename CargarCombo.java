/*
    11-4
    Gian Marco Salcedo
    Clase que permite cargar un combo con el nombre y el ID
 */
package modaexpress_gm;


public class CargarCombo {
    //atributos
    private String nom;
    private int id;
    
    //metodo constructor
    public CargarCombo(int n, String m){
        nom = m;
        id = n;
    }
    
    //metodo para consultar el id
    public int getId(){
        return id;
    }
    
    //metodo para consultar el nombre
    public String toString(){
        return nom;
    }
}

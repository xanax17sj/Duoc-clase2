/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pizzeriaa;

/**
 *
 * @author Duoc
 */
public class Pizzeriaa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        System.out.println(" ***Bienvenidos a la pizzeria el negrito ojos claros***/n");
        
       pizza pizza1= new pizza("Peperonni","Mediana","Delgada");
       
       String nombre=pizza1.getNombre();
       String tamaño=pizza1.getTamaño();
       String maza=pizza1.getMasa();
       
       System.out.println("Usted a comprado una pizza :" +nombre + "Tamaño" + tamaño + "maza " +maza );
       
       //ahora cambiar el tamaño de la pizza
       pizza1.setTamaño("Grande");
         System.out.println("Usted a comprado una pizza :" +nombre + "Tamaño" +pizza1.getTamaño() + "maza " +maza );
       
    }
    
}

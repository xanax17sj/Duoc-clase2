/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pizzeriaa;

/**
 *
 * @author Duoc
 */
public class pizza {
    //declaracion de atributos
    
    public String nombre;
    public String tamaño;
    public String masa;
    
    //se crea metodo constructor

    public pizza(String nombre, String tamaño, String masa) {
        this.nombre = nombre;
        this.tamaño = tamaño;
        this.masa = masa;
    }
    
    //se crean los acsesadores y  mutadores (gretter and setter)

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTamaño() {
        return tamaño;
    }

    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
    }

    public String getMasa() {
        return masa;
    }

    public void setMasa(String masa) {
        this.masa = masa;
    }
    //metodos propios o customer
    public void preparar(){
        System.out.println("la pizza esta lista ");
    }
    public void calentar (){
        System.out.println("la pizza esta lista ");
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package holamundo;

/**
 *
 * @author HP
 */
public class Holamundo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        estudiante a1= new estudiante();
       a1.nombre="mario";
       a1.apellido="Palma";
       a1.cedula=1111;
       a1.imprimir();
       
       estudiante a2= new estudiante();
       a2.nombre="mario";
       a2.apellido=" Palma";
       a2.cedula=1111;
       a2.imprimir();
       
       maestro m1=new maestro();
       m1.nombre=" alicia";
       m1.telefono=" 09999999";
       
       m1.imprimirnombre();
       m1.imprimir();
    }
    
}

public class Empleado {
    
    private String nombre;
    private double sueldo;

    public Empleado (String nombre, double sueldo) {
        
        this.nombre = nombre;
        this.sueldo = sueldo;
    }



    public void setNombre(String nombre){
        
        this.nombre = nombre;
    }

    public void setSueldo(double sueldo){
        
        this.sueldo = sueldo;
    }

    public String getNombre(){

        return this.nombre;
    }

    public double getSueldo(){

        return this.sueldo;
    } 

    
    
    public void  mostrarDatos (){
      System.out.println("\nEmpleado: "+ getNombre() + " - " + getSueldo());  
    }

}

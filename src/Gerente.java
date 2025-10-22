public class Gerente extends Empleado {

    private String departamento;

    public Gerente (String nombre, double sueldo, String departamento){

         super(nombre, sueldo);
         this.departamento = departamento;

    }


        public void setDepartamento(String departamento){

        this.departamento = departamento;
    }
    

    public String getDepartamento(){
        return this.departamento;
    }



    @Override

      public void  mostrarDatos (){
      System.out.println("\nGerente: " + getNombre()+", Departamento: "+getDepartamento() + ", Sueldo: " + getSueldo());  
    }
}
    


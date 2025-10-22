public class App {
    public static void main(String[] args) throws Exception {

        Empleado e1 = new Empleado("Tobias", 2000000);
        Desarrollador d1 = new Desarrollador("Benjamin", 1000000, "JavaScript");
        Gerente g1 = new Gerente("Valentin", 5000000, "Comercio");
        Empresa em1 = new Empresa();
        Empleado[] empleados = { e1, d1, g1 };

        // e1.mostrarDatos();
        // d1.mostrarDatos();
        // g1.mostrarDatos();


        // polimorfismo
        em1.mostrarInformacion(e1);
        em1.mostrarInformacion(d1);
        em1.mostrarInformacion(g1);

        // Ordenamiento de empleados por sueldo
        em1.ordenarPorSueldo(empleados);

        // Busqueda por nombre
        Empleado empleadoEncontrado = em1.buscarPorNombre(empleados, "Tobias");

        if (empleadoEncontrado != null) {
            System.out.println("\nEmpleado Encontrado: " +
                    empleadoEncontrado.getNombre() + ", Sueldo: " + empleadoEncontrado.getSueldo());
        } else {
            System.out.println("\nEmpleado no encontrado");
        }

    }
}



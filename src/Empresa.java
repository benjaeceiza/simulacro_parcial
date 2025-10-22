public class Empresa {
    
    // polimorfiste, muestra los datos de empleado
    public void mostrarInformacion(Empleado empleado) {

        empleado.mostrarDatos();
    }

    public void ordenarPorSueldo(Empleado[] empleados) {
        
        // ordena los empleados de mayor a menos respecto al sueldo
        for (int i = 0; i < empleados.length - 1; i++) {
            for (int j = 0; j < empleados.length - 1 - i; j++) {
                if (empleados[j].getSueldo() < empleados[j + 1].getSueldo()) {
                    Empleado aux = empleados[j];
                    empleados[j] = empleados[j + 1];
                    empleados[j + 1] = aux;
                }
            }
        }

        // imprime los empleados
        for (int i = 0; i < empleados.length; i++) {
            System.out.println("Nombre :" + empleados[i].getNombre() + " - " + "Sueldo: " + empleados[i].getSueldo());
        }
    }
     
    // busca empleado
    public Empleado buscarPorNombre(Empleado[] empleados, String nombreBuscado) {
        Empleado encontrado = null;
        for (int i = 0; i < empleados.length; i++) {
            if (empleados[i].getNombre().equalsIgnoreCase(nombreBuscado)) {
                encontrado = empleados[i];
                break;
            }
        }

        return encontrado;
    }

}

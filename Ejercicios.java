public class Ejercicios {

    public static void main(String[] args) {

        
        // DECLARACIÓN DE VARIABLES
        

        int edad = 20;

        double promedio = 89.5;

        float temperatura = 32.8f;

        boolean estudianteActivo = true;

        String nombre = "Nicole";

        final double PI = 3.1416;


        
        // MOSTRAR VARIABLES
        

        System.out.println("Nombre: " + nombre);

        System.out.println("Edad: " + edad);

        System.out.println("Promedio: " + promedio);

        System.out.println("Temperatura: " + temperatura);

        System.out.println("Estudiante activo: " + estudianteActivo);

        System.out.println("Valor de PI: " + PI);


        
        // CONVERSIONES DE DATOS
        

        String numeroTexto = "200";

        int numeroEntero = Integer.parseInt(numeroTexto);

        float numeroDecimal = Float.parseFloat(numeroTexto);

        System.out.println("Texto convertido a entero: " + numeroEntero);

        System.out.println("Texto convertido a float: " + numeroDecimal);


        
        // CONVERTIR NUMERO A TEXTO
       
        float precio = 23.84f;

        String precioTexto = Float.toString(precio);

        System.out.println("Float convertido a String: " + precioTexto);


        
        // USO DE trim()
       
        String textoConEspacios = " 300 ";

        int valor = Integer.parseInt(textoConEspacios.trim());

        System.out.println("Valor sin espacios: " + valor);


       
        // EJEMPLO DE TIPO REFERENCIA

        String carrera = "Ingenieria de Software";

        System.out.println("Carrera: " + carrera);

    }
}
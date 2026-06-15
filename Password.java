import java.util.Scanner;

public class Password {
    public static void main(String[] args) {
        //creacion y validacion de password
        Scanner entrada = new Scanner(System.in);
        String contraseña;
        int longitud = 1;
        while( longitud < 6){
            System.out.print("\n\tPorfavor crea una contraseña que contenga al menos 6 digitos: ");
            contraseña = entrada.nextLine();
            longitud = contraseña.length();
            System.out.println("\tLa longitud de la contraseña es: "+longitud);   
        }
        System.out.println("\tTu contraseña es aprobada.");
        
    }
}

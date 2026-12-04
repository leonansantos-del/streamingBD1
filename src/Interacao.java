import java.util.Scanner;
public class Interacao {
    public static String definir(String coluna){
        Scanner input = new Scanner(System.in);
        String textoDigitado;
        
        System.out.println(coluna + ": ");
        textoDigitado = input.nextLine();
        
        return textoDigitado;
    }
}

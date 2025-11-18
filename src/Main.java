import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime una frase: ");
        String frase = sc.nextLine();

        char[] letras = frase.toCharArray();

        for (int i = 0; i < letras.length; i++) {
            if (letras[i] == 'a' || letras[i] == 'e' || letras[i] == 'i' || letras[i] == 'o' || letras[i] == 'u') {
                System.out.print(letras[i] + "p" + letras[i]);
            }else {
                System.out.print(letras[i]);
            }
        }
    }
}
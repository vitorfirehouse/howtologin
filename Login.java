
import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String usuarioCorreto = "Vitor";
        String senhaCorreta = "123456";

        int tentativas = 0;
        boolean loginFeito = false;

        while (tentativas < 5 && !loginFeito) {
            System.out.print("Digite o usuário: ");
            String usuarioDigitado = scanner.nextLine();

            System.out.print("Digite a senha: ");
            String senhaDigitada = scanner.nextLine();

            if (usuarioDigitado.equals(usuarioCorreto) && senhaDigitada.equals(senhaCorreta)) {
                System.out.println("Bem-vindo, Vitor!");
                loginFeito = true;
            } else {
                tentativas++;
                System.out.println("Login inválido! Tentativa " + tentativas + " de 5.");
            }
        }

        if (!loginFeito) {
            System.out.println("Acesso bloqueado por 1 hora. Tente mais tarde.");
        }

        scanner.close();
    }
}
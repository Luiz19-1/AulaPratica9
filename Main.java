import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    SistemaLogin login= new SistemaLogin();
        System.out.print("Digite o usuario: ");
        String usuario = scanner.nextLine();
        System.out.print("Digite a senha: ");
        String senha = scanner.nextLine();

        try {
            login.fazerLogin(usuario, senha);

        } catch (LoginInvalidoException e) {System.out.println(" Credenciais incorretas");
        }

        scanner.close();
    }
    }
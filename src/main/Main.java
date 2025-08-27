package main;

import model.User;
import service.AudioheadService;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bem-vindo ao Audiohead!");
        System.out.print("Digite seu nome: ");
        String name = scanner.nextLine();
        String email;
        while (true) {
            System.out.print("Digite seu e-mail: ");
            email = scanner.nextLine();

            boolean isMatch = Pattern.compile("^\\S+@\\S+\\.\\S+$")
                    .matcher(email)
                    .matches();
            if (isMatch) {
                break;
            } else {
                System.out.println("O e-mail inserido não é válido. Tente novamente.");
            }
        }

        User user = new User(name, email);
        AudioheadService audioheadService = new AudioheadService(user);
        audioheadService.showMenu();
    }
}

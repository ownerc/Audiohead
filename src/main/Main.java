package main;

import model.User;
import service.AudioheadService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bem-vindo ao Audiohead!");
        System.out.print("Digite seu nome: ");
        String name = scanner.nextLine();

        System.out.print("Digite seu e-mail: ");
        String email = scanner.nextLine();

        User user = new User(name, email);
        AudioheadService audioheadService = new AudioheadService(user);
        audioheadService.showMenu();
    }
}

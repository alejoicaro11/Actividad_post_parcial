
package ui;

import java.util.Scanner;
import model.Controller;
import model.Pokemon;

public class Main {

    private Controller controller;
    private Scanner scanner;

    public Main() {
        scanner = new Scanner(System.in);
        controller = new Controller();
    }

    public static void main(String[] args) {
        Main main = new Main();
        main.run();
    }

    private void run() {
        System.out.println("Enter the pokemon's name:");
        String name = scanner.nextLine();
        
        System.out.println("Enter the pokemon's ability:");
        String ability = scanner.nextLine();

        controller.createPokemon(name, ability);

        Pokemon p = controller.getPokemon();
        if (p != null) {
            System.out.println("--- Pokemon data entered ---");
            System.out.println("Name: " + p.getName());
            System.out.println("Ability: " + p.getAbility().getName()); // Obtienes el nombre de la habilidad
        } else {
            System.out.println("No Pokemon data was entered.");
        }
    }
}
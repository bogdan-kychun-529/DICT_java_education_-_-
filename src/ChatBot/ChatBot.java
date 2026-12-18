package ChatBot;

import java.util.Scanner;

public class ChatBot {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Hello! My name is MyBot.");
        System.out.println("I was created in 2026.");
        System.out.println("Please, remind me your name.");

        String name = scanner.nextLine();
        System.out.println("What a great name you have, " + name + "!");
    }
}


package com.aviet;

/**
 * Classe principale du projet d'intégration continue.
 */
public class App {
    public static String message() {
        return "Bonjour Jenkins";
    }

    public static void main(String[] args) {
        System.out.println(message());
    }
}

package com.homework;

import com.github.lalyos.jfiglet.FigletFont;

public class HelloWorld {
    
    public static void main(String[] args) {
        String name;
        String language;
        
        // Parse command line arguments
        if (args.length == 0) {
            System.err.println("Error: Name is required!");
            System.err.println("Usage: java -jar hello-world.jar <name> [language]");
            System.exit(1);
            return;
        }
        
        name = args[0];
        
        // Default to Hungarian if no language specified
        if (args.length == 1) {
            language = "hun";
        } else {
            language = args[1].toLowerCase();
        }
        
        // Get greeting based on language
        String greeting = getGreeting(language, name);
        
        if (greeting == null) {
            System.err.println("Error: Unknown language '" + args[1] + "'");
            System.err.println("Supported languages: hun (Hungarian), eng (English), hin (Hindi)");
            System.exit(1);
            return;
        }
        
        // Print greeting
        System.out.println(greeting);
        
        // Optional: Use ASCII art for enhanced output
        try {
            String asciiArt = FigletFont.convertOneLine(name);
            System.out.println("\n" + asciiArt);
        } catch (Exception e) {
            // If ASCII rendering fails, just skip it
        }
    }
    
    private static String getGreeting(String language, String name) {
        switch (language) {
            case "hun":
            case "hungarian":
                return "Szia, " + name + "!";
            case "eng":
            case "english":
                return "Hello, " + name + "!";
            case "hin":
            case "hindi":
                return "Namaste, " + name + "!";
            default:
                return null; // Unknown language
        }
    }
}

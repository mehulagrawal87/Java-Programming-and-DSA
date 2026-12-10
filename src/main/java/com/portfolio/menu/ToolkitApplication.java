package com.portfolio.menu;

import com.portfolio.utilities.ConsolePrinter;
import com.portfolio.utilities.InputReader;

import java.util.List;

/**
 * Top-level console controller orchestrating the main menu and dispatching
 * to modular {@link MenuHandler} sections.
 */
public class ToolkitApplication {

    private final InputReader input;
    private final List<MenuHandler> handlers;

    public ToolkitApplication() {
        this(new InputReader());
    }

    public ToolkitApplication(InputReader input) {
        this(input, List.of(
                new CoreJavaMenu(),
                new OopMenu(),
                new DataStructuresMenu(),
                new SearchingMenu(),
                new SortingMenu(),
                new StringMenu(),
                new RecursionMathMenu()
        ));
    }

    public ToolkitApplication(InputReader input, List<MenuHandler> handlers) {
        if (input == null || handlers == null) {
            throw new IllegalArgumentException("InputReader and handlers must not be null.");
        }
        this.input = input;
        this.handlers = handlers;
    }

    /**
     * Runs the interactive console loop until the user selects Exit or input closes.
     */
    public void run() {
        ConsolePrinter.printBanner(
                "JAVA CORE PROGRAMMING AND DSA TOOLKIT",
                "Interactive Java 17 Portfolio | Core Java, OOP, Data Structures & Algorithms"
        );

        int exitOption = handlers.size() + 1;
        try {
            while (true) {
                printMainMenu(exitOption);
                int choice = input.readIntInRange("Choose a section (1-" + exitOption + "): ", 1, exitOption);
                if (choice == exitOption) {
                    System.out.println("\nThank you for exploring the Java Core Programming and DSA Toolkit. Goodbye!");
                    return;
                }
                MenuHandler selected = handlers.get(choice - 1);
                selected.handle(input);
            }
        } catch (InputReader.EndOfInputException ex) {
            System.out.println("\nInput stream closed. Exiting application cleanly.");
        }
    }

    private void printMainMenu(int exitOption) {
        ConsolePrinter.printSectionHeader("MAIN MENU");
        for (int i = 0; i < handlers.size(); i++) {
            System.out.printf("  %d. %s%n", i + 1, handlers.get(i).getTitle());
        }
        System.out.printf("  %d. Exit Application%n", exitOption);
        ConsolePrinter.printDivider();
    }
}

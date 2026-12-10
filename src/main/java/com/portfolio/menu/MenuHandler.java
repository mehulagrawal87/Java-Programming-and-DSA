package com.portfolio.menu;

import com.portfolio.utilities.InputReader;

/**
 * Contract for a self-contained console menu section (Strategy pattern),
 * keeping {@link ToolkitApplication} open for extension and closed for modification.
 */
public interface MenuHandler {

    /**
     * Display title shown in the main menu.
     */
    String getTitle();

    /**
     * Runs the interactive submenu loop until the user chooses to return.
     */
    void handle(InputReader input);
}

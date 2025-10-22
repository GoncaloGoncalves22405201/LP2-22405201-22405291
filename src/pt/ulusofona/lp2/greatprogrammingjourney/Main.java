package pt.ulusofona.lp2.greatprogrammingjourney;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        GameManager gm = new GameManager();

        String[][] players = {
                {"1", "Ana", "Java;Python", "BLUE"},
                {"2", "Bruno", "C;C++", "GREEN"}
        };

        boolean success = gm.createInitialBoard(players, 20);
        System.out.println("Board created: " + success);

        if (success) {
            System.out.println("Current player ID: " + gm.getCurrentPlayerID());
            System.out.println("Player info: " + gm.getProgrammerInfoAsStr(1));

            JPanel authorsPanel = gm.getAuthorsPanel();
            System.out.println("Authors panel: " + authorsPanel);

            gm.moveCurrentPlayer(3);
            System.out.println("After move - Current player ID: " + gm.getCurrentPlayerID());
            System.out.println("Player 1 position: " + gm.getProgrammerInfo(1)[4]);
        }
    }
}

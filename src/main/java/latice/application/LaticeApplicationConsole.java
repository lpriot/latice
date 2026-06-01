package latice.application;

import java.util.ArrayList;
import java.util.Scanner;

import latice.model.Deck;
import latice.model.GameBoard;
import latice.model.Player;
import latice.model.Tiles;
import latice.model.TilesFactory;
import latice.model.TilesRack;
public class LaticeApplicationConsole {
	
    public static String globalMessage = null;

	public static void main(String[] args) {
		System.out.println("-------------------------------------------------------");
		System.out.println("-- Bienvenue dans notre magnifique jeu de latice ! --");
		System.out.println("-------------------------------------------------------");
		
		GameBoard gameBoard = new GameBoard(9,9);
		Player playerOne;
		Player playerTwo;
		int nbCycleMax = 20;
		int playerOnePoints = 0;
		int playerTwoPoints = 0;
		final int playerOneId = 1;
		final int playerTwoId = 2;
		Deck deckPlayerOne;
		Deck deckPlayerTwo;
		TilesRack rackPlayerOne;
		TilesRack rackPlayerTwo;
		TilesFactory tilesFactory = new TilesFactory();
		ArrayList<Tiles> tilesPlayerOne = new ArrayList<>();
		ArrayList<Tiles> tilesPlayerTwo = new ArrayList<>();
		
		//creation decks
		deckPlayerOne = new Deck(tilesPlayerOne);
		deckPlayerTwo = new Deck(tilesPlayerTwo);
		
		tilesFactory.createAndDistribute(deckPlayerOne, deckPlayerTwo);
		
		//creation racks
		rackPlayerOne = new TilesRack(deckPlayerOne);
		rackPlayerTwo = new TilesRack(deckPlayerTwo);
		
		rackPlayerOne.pick();
		rackPlayerTwo.pick();
		
		//creation players
		playerOne = new Player(rackPlayerOne,playerOnePoints,playerOneId);
		playerTwo = new Player(rackPlayerTwo,playerTwoPoints,playerTwoId);
		
		System.out.println("");
		System.out.println("-------------------------------------------------------");
		System.out.println("------------- Rack player one -------------------------");
		System.out.println("-------------------------------------------------------");
		System.out.println(rackPlayerOne.toString());
		System.out.println("");
		System.out.println("-------------------------------------------------------");
		System.out.println("------------- Rack player two -------------------------");
		System.out.println("-------------------------------------------------------");
		System.out.println(rackPlayerTwo.toString());
		System.out.println("");
		System.out.println("-------------------------------------------------------");
		System.out.println("------------- Game Board ------------------------------");
		System.out.println("-------------------------------------------------------");
		gameBoard.printBoard();
		System.out.println("");
		
		for (int cycle = 1;cycle < nbCycleMax; cycle++) {
			if ( cycle % 2 != 0) {
				playerCycle(playerOne,gameBoard);
			}
			else {
				playerCycle(playerTwo,gameBoard);
			}
		}

		menuDisplay(null);
		System.out.println(userInput());
	}
	
	public static class ActionResult {
	    public String errorMessage;
	    public String infoMessage;

	    public ActionResult(String errorMessage, String infoMessage) {
	        this.errorMessage = errorMessage;
	        this.infoMessage = infoMessage;
	    }
	}
	
	public static void playerCycle(Player player, GameBoard board) {
	       boolean mustReplay;

	        do {
	            mustReplay = false;
	            clearConsole();

	            if (globalMessage != null) {
	                System.out.println(globalMessage);
	                System.out.println();
	                globalMessage = null;
	            }


		System.out.println("-------------------------------------------");
		System.out.println("------------- PLAYER "+ player.getIdPlayer() +"---------------------");
		System.out.println("-------------------------------------------");
		board.printBoard();
		System.out.println(player.getTilesRack().toString());
		menuDisplay(player);

        int choice = userInput();

        ActionResult result = playerAction(choice, player, board);

        if (result.errorMessage != null) {
            globalMessage = result.errorMessage;
            mustReplay = true;
        } else {
            globalMessage = result.infoMessage;
        }

    } while (mustReplay);
}


	public static void menuDisplay(Player player) {
		System.out.println("");
		System.out.println("-------------------------------------------");
		System.out.println("------------- MENU ------------------------");
		System.out.println("-------------------------------------------");
		System.out.println(" 1 - PLAY A TILE ");
        
		if (player != null && player.getPoints() < 2)
            System.out.println(" 2 - BUY AN ACTION (Not enough points)");
        else
            System.out.println(" 2 - BUY AN ACTION ");

        System.out.println(" 3 - EXCHANGE YOUR RACK ");
        System.out.println(" 4 - PASS YOUR TURN ");
    }

	
	public static int userInput() {
		int input = 0;
		boolean validInput = false;
		while (!validInput) {
	        Scanner scanner = new Scanner(System.in);
	        System.out.print("Enter a number : ");
	        if (!scanner.hasNextInt()) {
	        	System.out.println("Please enter a number");
	        	input = 0;
	        }
	        else {
	        	input = scanner.nextInt();
	        	validInput = true;
	        }
	        
		}
		return input;
	}
	

	public static ActionResult playerAction(int playerChoice, Player player, GameBoard board) {
	    int x = 0;
	    int y = 0;
	    int tileIndex = 0;

	    switch (playerChoice) {
	        case 1:
	            System.out.println("choose tile : ");
	            tileIndex = userInput() - 1;
	            System.out.println("choose column : ");
	            x = userInput();
	            System.out.println("choose raw : ");
	            y = userInput();
	            boolean success = player.play(x, y, board, tileIndex);

	            if (!success)
	                return new ActionResult("Invalid move, try again", null);

	            return new ActionResult(null, null);

	        case 2:
	            if (player.getPoints() < 2)
	                return new ActionResult("Not enough points to buy an action", null);

	            player.buy();
	            return new ActionResult(null, "Player " + player.getIdPlayer() + " bought an action.");

	        case 3:
	            player.exchange();
	            return new ActionResult(null, "Player " + player.getIdPlayer() + " exchanged rack.");

	        case 4:
	            player.pass();
	            return new ActionResult(null, "Player " + player.getIdPlayer() + " passed their turn.");

	        default:
	            return new ActionResult("Invalid selection", null);
	    }
	}

	
	public static void clearConsole() {
	    for (int i = 0 ; i<50; i++) 
	    	System.out.println();
	}
}
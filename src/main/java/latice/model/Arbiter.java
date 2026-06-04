package latice.model;

import java.util.ArrayList;
import java.util.Scanner;


public class Arbiter {
	private int winner = 0;
	private ArrayList<Player> players;
	private GameBoard board;
	private String globalMessage = null;
	private final int nbCycleMax = 10;
	
	
	
	public GameBoard getBoard() {
		return board;
	}

	public void setBoard(GameBoard board) {
		this.board = board;
	}
	
	public Boolean doesItWinBeforeEnd(Player player) {
		int deckSizeOne = player.getTilesRack().getDeck().getTilesNumber();
		int rackSizeOne = player.getTilesRack().getTiles().size();
		
		if( (deckSizeOne == 0 )&&(rackSizeOne == 0)) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public Player theWinnerIs(Player playerOne, Player playerTwo) {
		int deckSizeOne = playerOne.getTilesRack().getDeck().getTilesNumber();
		int rackSizeOne = playerOne.getTilesRack().getTiles().size();
		int deckSizeTwo = playerTwo.getTilesRack().getDeck().getTilesNumber();
		
		if(( (deckSizeOne == 0 )&&(rackSizeOne == 0)) || (deckSizeOne < deckSizeTwo)) {
			return playerOne;
		}
		else {
			return playerTwo;
		}
	}

	public void game() {
		int cycle = 0;
		int winnerIndex = 0;
		Player currentPlayer;
		int currentWinnerSize;
		int currentSize;
		Player currentWinner;
		while ((cycle <= nbCycleMax)&&(this.winner == 0)) {
			for (Player player : players) {
				playerCycle(player,this.board);
			}
			cycle = cycle + 1;
		}
		if (winner == 0) {
			for (int index = 0; index < players.size(); index ++) {
				currentPlayer = players.get(index);
				currentWinner = players.get(winnerIndex);
				currentSize = currentPlayer.getTilesRack().getDeck().getTilesNumber();
				currentWinnerSize = currentWinner.getTilesRack().getDeck().getTilesNumber();
				
				if (currentSize < currentWinnerSize) {
					winnerIndex = index;
					winner = currentPlayer.getIdPlayer();
				}
				else {
					winner = currentWinner.getIdPlayer();
				}
			}
		}
		clearConsole();
		System.out.println("-------------------------------------------");
		System.out.println("------------- PLAYER "+this.winner+" ------------------------");
		System.out.println("------------- A GAGNE ! ------------------------");
		System.out.println("-------------------------------------------");
	}
	
	public int getWinner() {
		return winner;
	}

	public void setWinner(int winner) {
		this.winner = winner;
	}

	public ArrayList<Player> getPlayers() {
		return players;
	}

	public void setPlayers(ArrayList<Player> players) {
		this.players = players;
	}

	public static class ActionResult {
	    public String errorMessage;
	    public String infoMessage;

	    public ActionResult(String errorMessage, String infoMessage) {
	        this.errorMessage = errorMessage;
	        this.infoMessage = infoMessage;
	    }
	}
	
	public void menuDisplay(Player player) {
		System.out.println("");
		System.out.println("-------------------------------------------");
		System.out.println("------------- MENU ------------------------");
		System.out.println("-------------------------------------------");
		System.out.println(" 1 - PLAY A TILE ");
        
		if (player != null && player.getPoints() <= 2)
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
	
	public void playerCycle(Player player, GameBoard board) {
		boolean mustReplay;
		do {
			mustReplay = false;
			clearConsole();
			
			if (this.globalMessage != null) {
				System.out.println(this.globalMessage);
				System.out.println();
				this.globalMessage = null;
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
		
		if (player.getTilesRack().getTiles().size() == 0) {
			this.winner = player.getIdPlayer();
		}
	}
		
		
	
}

package latice.application;

import java.util.ArrayList;
import java.util.Scanner;

import latice.model.Arbiter;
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
		System.out.println("-- Welcome to our wonderful Lattice game! --");
		System.out.println("-------------------------------------------------------");
		
		GameBoard gameBoard = new GameBoard(9,9);
		Arbiter arbiter = new Arbiter();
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
		ArrayList<Player> players = new ArrayList<Player>();
		
		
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
		

		players.add(playerOne);
		players.add(playerTwo);
		
		arbiter.setPlayers(players);
		arbiter.setBoard(gameBoard);
		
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
		
		arbiter.game();
		

	}
	

}
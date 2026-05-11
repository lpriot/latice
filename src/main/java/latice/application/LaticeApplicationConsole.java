package latice.application;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

import latice.model.Deck;
import latice.model.GameBoard;
import latice.model.Player;
import latice.model.TileColors;
import latice.model.TileShapes;
import latice.model.Tiles;
import latice.model.TilesRack;

public class LaticeApplicationConsole {

	public static void main(String[] args) {
		System.out.println("-------------------------------------------------------");
		System.out.println("-- Bienvenue dans notre magnifique jeu de latice ! --");
		System.out.println("-------------------------------------------------------");
		
		GameBoard gameBoard = new GameBoard(9,9);
		Player playerOne;
		Player playerTwo;
		int playerOnePoints = 0;
		int playerTwoPoints = 0;
		final int playerOneId = 1;
		final int playerTwoId = 2;
		Deck deckPlayerOne;
		Deck deckPlayerTwo;
		TilesRack rackPlayerOne;
		TilesRack rackPlayerTwo;
		ArrayList<Tiles> orderedTiles= new ArrayList<>();		
		ArrayList<Tiles> shuffledTiles= new ArrayList<>();
		ArrayList<Tiles> tilesPlayerOne = new ArrayList<>();
		ArrayList<Tiles> tilesPlayerTwo = new ArrayList<>();
		Random random = new Random();
		
		//creation of the board
		
		
		//tiles initialisation of all tiles
		for (TileColors colors : TileColors.values()) {
			for (TileShapes shapes : TileShapes.values()) {
				orderedTiles.add(new Tiles(colors,shapes));
				orderedTiles.add(new Tiles(colors,shapes));
			}
		}
		
		//tiles shuffle to randomise game
		for (int i = 1 ; i <= 72;i++) {
			int rand = random.nextInt(orderedTiles.size());
			shuffledTiles.add(orderedTiles.get(rand));
			orderedTiles.remove(rand);
		}
		
		//cut to make two decks
		for(int i=0;i<72;i++) {
			if(i<=35) {
				tilesPlayerOne.add(shuffledTiles.get(i));
			}
			else {
				tilesPlayerTwo.add(shuffledTiles.get(i));
			}
		}
		
		//creation decks
		deckPlayerOne = new Deck(tilesPlayerOne.size(),tilesPlayerOne);
		deckPlayerTwo = new Deck(tilesPlayerTwo.size(),tilesPlayerTwo);
		
		//creation racks
		rackPlayerOne = new TilesRack(deckPlayerOne);
		rackPlayerTwo = new TilesRack(deckPlayerTwo);
		
		rackPlayerOne.pick(deckPlayerOne);
		rackPlayerTwo.pick(deckPlayerTwo);
		
		//creation players
		playerOne = new Player(rackPlayerOne,playerOnePoints,playerOneId);
		playerTwo = new Player(rackPlayerTwo,playerTwoPoints,playerTwoId);
		
		
	}
	
	public void displayerPlayer(Player player) {
		System.out.println("------------");
		System.out.println("player x");
		System.out.println("------------");
	}
	
	public void menu() {
		System.out.println("--------------------");
		System.out.println("|\\/| -- |\\| | |");
		System.out.println("|  | |- | | |_|");
		System.out.println("--------------------");
		System.out.println(" 1 - play a tile");
		System.out.println(" 2 - buy an action");
		System.out.println(" 3 - exchange rack");
		System.out.println(" 4 - pass");
	}
	
	public int saisi() {
		Scanner in = new Scanner(System.in);
		int saisi = 0;
		while((saisi<1)&&(saisi>4)) {
			saisi = in.nextInt();
		}
		return saisi;
	}

}

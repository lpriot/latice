package latice.application;

import java.util.ArrayList;
import java.util.Random;

import latice.model.Deck;
import latice.model.TileColors;
import latice.model.TileShapes;
import latice.model.Tiles;

public class LaticeApplicationConsole {

	public static void main(String[] args) {
		System.out.println("-------------------------------------------------------");
		System.out.println("-- Bienvenue dans notre magnifique jeu de latice ! --");
		System.out.println("-------------------------------------------------------");

		Deck deckPlayerOne;
		Deck deckPlayerTwo;
		ArrayList<Tiles> orderedTiles= new ArrayList<>();		
		ArrayList<Tiles> shuffledTiles= new ArrayList<>();
		ArrayList<Tiles> tilesPlayerOne = new ArrayList<>();
		ArrayList<Tiles> tilesPlayerTwo = new ArrayList<>();
		Random random = new Random();
		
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
	}

}

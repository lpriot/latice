package latice.application;

import java.util.ArrayList;

import latice.model.Deck;
import latice.model.TileColors;
import latice.model.TileShapes;
import latice.model.Tiles;
import latice.model.TilesFactory;

public class LaticeTestCases {

	public static void main(String[] args) {
		
		TilesFactory factory = new TilesFactory();
		Boolean shuffled = false;
		ArrayList<Tiles> orderedTiles = new ArrayList<Tiles>();
		ArrayList<Tiles> shuffledTiles = new ArrayList<Tiles>();
		ArrayList<Tiles> tilesPlayerOne = new ArrayList<>();
		ArrayList<Tiles> tilesPlayerTwo = new ArrayList<>();
		Deck deckPlayerOne = new Deck(tilesPlayerOne);
		Deck deckPlayerTwo = new Deck(tilesPlayerTwo);
		
		orderedTiles = factory.createOrderedTiles();
		
		if (orderedTiles.size()==72) {
			System.out.println("number of tiles correct");
		}
		else {
			System.out.println("number of tiles incorrect");
		}
		
		shuffledTiles = factory.shuffleTiles(orderedTiles);
		
		for (int i = 0; i < orderedTiles.size();i++) {
			TileColors orderedColor = orderedTiles.get(i).getColors();
			TileColors shuffledColor = shuffledTiles.get(i).getColors();
			TileShapes orderedShape = orderedTiles.get(i).getShapes();
			TileShapes shuffledShape = shuffledTiles.get(i).getShapes();
			if ((orderedColor!=shuffledColor)||(orderedShape!=shuffledShape)) {
				shuffled=true;
			}
		}
		
		if (shuffled == true) {
			System.out.println("tiles are shuffled");
		}
		else {
			System.out.println("tiles aren't shuffled");
		}
		
		TilesFactory.createAndDistribute(deckPlayerOne, deckPlayerTwo);
		
		if ((deckPlayerOne.getTiles().size()==orderedTiles.size()/2)&&(deckPlayerTwo.getTiles().size()==orderedTiles.size()/2)) {
			System.out.println("decks correctly distributed");
		}
		else {
			System.out.println("decks uncorrectly distributed");
		}
		
	}

}

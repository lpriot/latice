package latice.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

public class DeckTest {
	
	@Test
	public void deck_construction() {
		TilesFactory factory = new TilesFactory();
		ArrayList<Tiles> tiles = factory.createOrderedTiles();
		
		Deck deck = new Deck(tiles);
		
		assertEquals(deck.getTilesNumber(),tiles.size());
		assertArrayEquals(deck.getTiles().toArray(),tiles.toArray());
	}
	
	@Test
	public void deck_set_tiles_test() {
		TilesFactory factory = new TilesFactory();
		ArrayList<Tiles> tiles = factory.createOrderedTiles();
		ArrayList<Tiles> unorderedTiles = factory.shuffleTiles(tiles);
		Deck deck = new Deck(tiles);
		
		deck.setTiles(unorderedTiles);
		
		assertNotEquals(unorderedTiles.toArray(),tiles.toArray());
	}
	@Test
	public void deck_rm_first_tile() {
		TilesFactory factory = new TilesFactory();
		ArrayList<Tiles> tiles = factory.createOrderedTiles();
		ArrayList<Tiles> referenceTiles = factory.createOrderedTiles();
		
		
		Deck deck = new Deck(tiles);
		deck.rmFirstTile();
		
		assertEquals(deck.getTilesNumber(),referenceTiles.size()-1);
	}

}

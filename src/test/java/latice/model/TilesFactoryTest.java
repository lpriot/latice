package latice.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;


public class TilesFactoryTest {
	
	@Test
	public void tiles_factory_ordered_tiles_creation() {
		TilesFactory factory = new TilesFactory();
		ArrayList<Tiles> tiles = new ArrayList<Tiles>();
		int index = 0;
		
		tiles = factory.createOrderedTiles();
		

        for (TileColors color : TileColors.values()) {
            for (TileShapes shape : TileShapes.values()) {
            	assertEquals(color,tiles.get(index).getColors());
            	assertEquals(shape,tiles.get(index).getShapes());
            	index ++;
            	assertEquals(color,tiles.get(index).getColors());
            	assertEquals(shape,tiles.get(index).getShapes());
            	index ++;
            }
        }
		
	}
	
	@Test
	public void tiles_factory_shuffle_tiles() {
		TilesFactory factory = new TilesFactory();
		ArrayList<Tiles> tiles = new ArrayList<Tiles>();
		ArrayList<Tiles> unorderedTiles = new ArrayList<Tiles>();
		
		tiles = factory.createOrderedTiles();
		unorderedTiles = factory.shuffleTiles(tiles);
		
		assertNotEquals(tiles.toArray(),unorderedTiles.toArray());
	}
	
	@Test
	public void tiles_factory_split_in_two_decks() {
		TilesFactory factory = new TilesFactory();
		ArrayList<Tiles> tiles = new ArrayList<Tiles>();
		tiles = factory.createOrderedTiles();
		Deck deckOne = new Deck(tiles);
		Deck deckTwo = new Deck(tiles);
		
		factory.splitIntoDecks(factory.shuffleTiles(tiles), deckOne, deckTwo);
		
		assertEquals(deckOne.getTiles().size(),deckTwo.getTiles().size());
	}
	
	@Test
	public void tiles_factory_draw_first() {
		TilesFactory factory = new TilesFactory();
		ArrayList<Tiles> tiles = new ArrayList<Tiles>();
		Deck deckOne = new Deck(tiles);
		Deck deckTwo = new Deck(tiles);
		tiles = factory.createOrderedTiles();
		Tiles firstTile;
		
		factory.splitIntoDecks(factory.shuffleTiles(tiles), deckOne, deckTwo);
		firstTile = deckOne.getTiles().get(0);
		
		assertEquals(firstTile,factory.drawFirstTile(deckOne));
		assertNotEquals(deckOne.getTiles().size(),tiles.size()/2);
	}
	
	@Test
	public void tiles_factory_create_and_distribute() {
		TilesFactory factory = new TilesFactory();
		ArrayList<Tiles> tiles = new ArrayList<Tiles>();
		Deck deckOne = new Deck(tiles);
		Deck deckTwo = new Deck(tiles);
		
		factory.createAndDistribute(deckOne, deckTwo);
		
		assertEquals(deckOne.getTiles().size(),deckTwo.getTiles().size());
		
	}
}

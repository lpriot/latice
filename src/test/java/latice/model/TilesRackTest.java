package latice.model;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

public class TilesRackTest {
	
	@Test
	public void tilesRack_initialisation() {
		ArrayList<Tiles> tiles = new ArrayList<Tiles>();
		TilesFactory factory = new TilesFactory();
		tiles = factory.createOrderedTiles();
		Deck deck = new Deck(tiles);
		TilesRack rack = new TilesRack(deck);
		rack.setTiles(tiles);
		
		assertEquals(tiles,rack.getTiles());
	}
	
	@Test
	public void tilesRack_setTiles() {
		ArrayList<Tiles> tiles = new ArrayList<Tiles>();
		TilesFactory factory = new TilesFactory();
		tiles = factory.createOrderedTiles();
		TilesRack rack = new TilesRack(null);
		
		rack.setTiles(tiles);
		
		assertEquals(tiles,rack.getTiles());
	}
	@Test
	public void tilesRack_is_empty() {

		TilesRack rack;
		
		rack= new TilesRack(null);
		
		assertTrue(rack.isEmpty());
	}
	@Test
	public void tilesRack_add_tile() {
		TilesRack rack;
		Tiles tile = new Tiles(TileColors.GREEN,TileShapes.BIRD);
		
		rack = new TilesRack(null);
		rack.addTile(tile);
		
		assertEquals(rack.getTiles().get(0),tile);
	}
	@Test
	public void tilesRack_pick_tile() {
		TilesFactory factory = new TilesFactory();
		ArrayList<Tiles> tiles = factory.createOrderedTiles();
		Deck deck = new Deck(tiles);
		TilesRack rack = new TilesRack(deck);
		ArrayList<Tiles> pick = new ArrayList<Tiles>();
		
		
		pick.add(deck.getTiles().get(0));
		pick.add(deck.getTiles().get(1));
		pick.add(deck.getTiles().get(2));
		pick.add(deck.getTiles().get(3));
		pick.add(deck.getTiles().get(4));
		rack.pick();
		
		
		assertEquals(rack.getTiles(),pick);
	}
	
	
}

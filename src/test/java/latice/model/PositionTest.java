package latice.model;


import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PositionTest {

	@Test
	public void position_initialisation() {
		Tiles tile = new Tiles(TileColors.YELLOW,TileShapes.FEATHER);
		Position position = new Position(4,4,Type.MOON,tile);
		
		assertEquals(4,position.getX());
		assertEquals(4,position.getY());
		assertEquals(Type.MOON,position.getType());
		assertEquals(tile,position.getTile());
	}
	
	@Test
	public void position_have_tile() {
		Tiles tile = new Tiles(TileColors.YELLOW,TileShapes.FEATHER);
		Position position = new Position(4,4,Type.MOON,tile);
		
		assertTrue(position.haveTile());
	}
	@Test
	public void position_not_have_tile() {
		Tiles tile = new Tiles(TileColors.YELLOW,TileShapes.FEATHER);
		Position position = new Position(4,4,Type.MOON,null);
		
		assertFalse(position.haveTile());
	}
	@Test
	public void position_set_tile() {
		Tiles tile = new Tiles(TileColors.YELLOW,TileShapes.FEATHER);
		Position position = new Position(4,4,Type.MOON,null);
		
		position.setTile(tile);
		
		assertEquals(tile,position.getTile());
	}
	
}

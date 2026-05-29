package latice.model;


import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TilesTest {
	
	@Test
	public void tile_creation() {
		TileShapes shape = TileShapes.BIRD;
		TileColors color = TileColors.YELLOW;
		
		Tiles tile = new Tiles(color,shape);
		
		assertEquals(tile.getColors(),color);
		assertEquals(tile.getShapes(),shape);
	}
	
	@Test
	public void tile_to_string() {
		TileShapes shape = TileShapes.BIRD;
		TileColors color = TileColors.YELLOW;
		
		Tiles tile = new Tiles(color,shape);
		String description = color.code() + shape.code() + "\u001B[0m";
		
		assertEquals(tile.toString(),description);		
	}
	
	@Test
	public void tile_equals() {

		TileShapes shape = TileShapes.BIRD;
		TileColors color = TileColors.YELLOW;
		
		Tiles tile = new Tiles(color,shape);
		Tiles otherTile = new Tiles(color,shape);
		
		assertTrue(tile.equals(otherTile));
	}

}

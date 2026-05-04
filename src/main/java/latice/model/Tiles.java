package latice.model;

public class Tiles {

	private Colors tileColors;
	private Shapes tileShapes;
	
	
	public Tiles(Colors tileColors, Shapes tileShapes) {
		this.tileColors = tileColors;
		this.tileShapes = tileShapes;
	}
	
	public Colors getTileColors() {
		return tileColors;
	}
	
	public Shapes getTileShapes() {
		return tileShapes;
	}
	
}

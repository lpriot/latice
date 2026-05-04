package latice.model;

public class Tiles {

	private TileColors colors;
	private TileShapes shapes;
	
	
	public Tiles(TileColors colors, TileShapes shapes) {
		super();
		this.colors = colors;
		this.shapes = shapes;
	}


	public TileColors getColors() {
		return colors;
	}


	public TileShapes getShapes() {
		return shapes;
	}
	
}

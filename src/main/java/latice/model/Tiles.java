package latice.model;

import java.util.Objects;

public class Tiles {

	@Override
	public String toString() {
		return colors.code() + shapes.code() + "\u001B[0m";
	}


	private TileColors colors;
	private TileShapes shapes;
	
	
	public Tiles(TileColors colors, TileShapes shapes) {
		this.colors = colors;
		this.shapes = shapes;
	}


	public TileColors getColors() {
		return colors;
	}


	public TileShapes getShapes() {
		return shapes;
	}


	@Override
	public int hashCode() {
		return Objects.hash(colors, shapes);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Tiles other = (Tiles) obj;
		return colors == other.colors && shapes == other.shapes;
	}
	
}

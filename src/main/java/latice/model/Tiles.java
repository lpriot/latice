package latice.model;

import java.io.Serializable;

public class Tiles implements Serializable {

    private static final long serialVersionUID = 1L;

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
}
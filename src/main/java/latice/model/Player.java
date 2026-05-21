package latice.model;

public class Player {

	private TilesRack tilesRack;
	private int points;
	private int idPlayer;
	
	public Player(TilesRack tilesRack, int points, int idPlayer) {
		this.tilesRack = tilesRack;
		this.points = points;
		this.idPlayer = idPlayer;
	}

	public int getPoints() {
		return points;
	}

	public void setPoints(int points) {
		this.points = points;
	}
	
	public TilesRack getTilesRack() {
		return tilesRack;
	}

	public int getIdPlayer() {
		return idPlayer;
	}
	
	public void exchange() {
		//TODO
	}

	public void pass() {
		//TODO
	}
	
	public void buy() {
		//TODO
	}
	

	public void play(int x,int y,GameBoard board) {
		//TODO
	}

}

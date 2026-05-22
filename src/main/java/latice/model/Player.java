package latice.model;

public class Player {

	private TilesRack tilesRack;
	private int points;
	private int idPlayer;
	private int nbAction;
	
	public Player(TilesRack tilesRack, int points, int idPlayer) {
		this.tilesRack = tilesRack;
		this.points = points;
		this.idPlayer = idPlayer;
		this.nbAction = 1;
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
		this.tilesRack.fillRack();
		this.nbAction --;
	}

	public void pass() {
		this.nbAction = 0;
	}
	
	public boolean buy() {
		int cost = 2;
		if (this.points < cost) {
			System.out.println("Vous n'avez pas asser de points !");
			return false;
		} else {
			this.nbAction ++;
			this.points = this.points - 2;
			return true;
		}
	}
	

	public void play(int x,int y,GameBoard board) {
		//TODO
	}

}

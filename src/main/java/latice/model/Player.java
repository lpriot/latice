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
	
	public boolean exchange() {
		if (this.nbAction < 1) {
			System.out.println("You have no shares left!");
			return false;
		} else {
			this.tilesRack.fillRack();
			// -- => NbAction - 1
			this.nbAction --;
			return true;
		}
	}

	public void pass() {
		this.nbAction = 0;
	}
	
	public boolean buy() {
		int cost = 2;
		if (this.points < cost) {
			System.out.println("You don't have enough points!");
			return false;
		} else {
			// ++ nbAction => +1
			this.nbAction ++;
			this.points = this.points - 2;
			return true;
		}
	}
	

	public boolean play(int x,int y,GameBoard board, int tileIndex) {
		if (this.nbAction < 1) {
			System.out.println("You have no shares left!");
			return false;
		} 
		
		if (tileIndex < 0 || tileIndex >= this.tilesRack.getTiles().size()) {
			System.out.println("Invalid tile Index !");
			return false;
		}
		
		Tiles tile = this.tilesRack.getTiles().get(tileIndex);
		
		if (!board.isValidPlacement(x, y, tile)) {
			System.out.println("Invalid placement!");
			return false;
		}
		
		board.setPositionnedTile(x, y, tile);
		
		this.tilesRack.rmTile(tileIndex);
		
		this.tilesRack.pick();
		
		this.nbAction--;
		
		return true;
		}
	}
	
		/*else {
			 Tiles tile = this.tilesRack.getTiles().get(tileIndex);
			 board.setPositionnedTile(x, y, tile);
		    this.tilesRack.rmTile(tileIndex);
        }
			this.nbAction --;
			return true;
		}
	}*/



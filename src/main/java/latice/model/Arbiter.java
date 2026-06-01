package latice.model;

public class Arbiter {
	private Player playerOne;
	private Player playerTwo;
	private final int nbCycleMax = 20;
	
	public Arbiter(Player playerOne, Player playerTwo) {
		this.playerOne = playerOne;
		this.playerTwo = playerTwo;
	}
	
	public void jeu() {
		for (int cycle = 0; cycle <= nbCycleMax; cycle ++) {
			
		}
	}
	
}

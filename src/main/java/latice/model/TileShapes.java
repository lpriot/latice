package latice.model;

public enum TileShapes {
	FEATHER("🪶"),
	BIRD("🐦"),
	TURTLE("🐢"),
	FLOWER("🌺"),
	GECKO("🦎"),
	DOLPHIN("🐬");
	
	private String code;
	
	private TileShapes(String code) {
		this.code=code;
	}
	
	public String code() {
		return this.code;
	}
}

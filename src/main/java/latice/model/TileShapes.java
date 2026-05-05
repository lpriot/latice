package latice.model;

public enum TileShapes {
	FEATHER("U\1fab6"),
	BIRD("U\1f426"),
	TURTLE("U\1f422"),
	FLOWER("U\1f4ae"),
	GECKO("U\1f98e"),
	DOLPHIN("U\1f42c");
	
	private String code;
	
	private TileShapes(String code) {
		this.code=code;
	}
	
	public String code() {
		return this.code;
	}
}

package latice.model;

public enum TileColors {
	YELLOW("\u001B[33m"),
	NAVY("\u001B[34m"),
	MAGENTA("\u001B[0;38;5;199;49m"),
	RED("\u001B[31m"),
	GREEN("\u001B[32m"),
	TEAL("\u001B[0;38;5;14;49m");

	private String code;
	
	private TileColors(String code) {
		this.code=code;
	}
	
	public String code() {
		return this.code;
	}
}

package latice.model;

public enum TileColors {
	YELLOW("\u001B[33m"+"Y"+"\u001B[0m"),
	NAVY("\u001B[34m"+"N"+"\u001B[0m"),
	MAGENTA("\u001B[0;38;5;199;49m"+"M"+"\u001B[0m"),
	RED("\u001B[31m"+"R"+"\u001B[0m"),
	GREEN("\u001B[32m"+"G"+"\u001B[0m"),
	TEAL("\u001B[0;38;5;14;49m"+"T"+"\u001B[0m");

	private String code;
	
	private TileColors(String code) {
		this.code=code;
	}
	
	public String code() {
		return this.code;
	}
}

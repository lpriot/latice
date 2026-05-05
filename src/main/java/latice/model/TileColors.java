package latice.model;

public enum TileColors {
	YELLOW("\e[32mY\e[0m"),
	NAVY("\e[34m"+"N"+"\e[0m"),
	MAGENTA("\e[35m"+"M"+"\e[0m"),
	RED("\e[31m"+"R"+"\e[0m"),
	GREEN,
	TEAL;

	private String code;
	
	private TileColors(String code) {
		this.code=code;
	}
	
	public String code() {
		return this.code;
	}
}

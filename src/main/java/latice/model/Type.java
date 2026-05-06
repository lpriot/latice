package latice.model;

public enum Type {
	SUN("☀"),
	SEA("🌊"),
	MOON("🌕");
	
	private String code;
	
	private Type(String code) {
		this.code=code;
	}
	
	public String code() {
		return this.code;
	}
}

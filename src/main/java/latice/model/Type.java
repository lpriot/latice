package latice.model;

public enum Type {
	SUN("u\263c"),
	SEA("u\1f30a"),
	MOON("u\1f315");
	
	private String code;
	
	private Type(String code) {
		this.code=code;
	}
	
	public String code() {
		return this.code;
	}
}

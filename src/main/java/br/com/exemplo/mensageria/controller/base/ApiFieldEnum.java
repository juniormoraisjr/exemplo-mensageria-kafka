package br.com.exemplo.mensageria.controller.base;

public enum ApiFieldEnum {
	
    STATUS("status"),
    
    SERVICE("service"),
    
    TIMESTAMP("timestamp"),
    
    MESSAGE("message"),
    
    EMAIL("email"),
    
    ERROR("error");

	private final String key;

	ApiFieldEnum(String key) {
		this.key = key;
	}

	public String key() {
		return key;
	}
	
}
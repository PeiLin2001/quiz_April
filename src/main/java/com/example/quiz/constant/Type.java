package com.example.quiz.constant;

public enum Type {
	
	SINGLE("單選"),
	MULTI("多選"),
	TEXT("簡答");
	
	private String type;

	private Type(String type) {
		this.type = type;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}
	
	public static boolean check(String input) {
		//寫法1
//		if(input.equalsIgnoreCase(Type.SINGLE.getType())
//				||input.equalsIgnoreCase(Type.MULTI.getType())
//				||input.equalsIgnoreCase(Type.TEXT.getType())){
//			return true;
//		}
//		return false;
		
		// Way 2 :
		for(Type item:values()) {
			if(input.equalsIgnoreCase(item.getType())) {
				return true;
			}
		}
		return false;
	}
	
	//是否是選擇題
	public static boolean isChoice(String input) {
		if(input.equalsIgnoreCase(Type.SINGLE.getType())
				||input.equalsIgnoreCase(Type.MULTI.getType())) {
			return true;
		}
		return false;
	}
	
	public static boolean isSingleType(String input) {
		return input.equalsIgnoreCase(Type.SINGLE.getType());
	}
	
}

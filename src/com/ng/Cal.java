package com.ng;

public class Cal extends CalImpl{

	@Override
	public double add(int a, int b) {
		
		return 0;
	}

	@Override
	public double sub(int a, int b) {
		
		return 0;
	}

	@Override
	public double mul(int a, int b) {
		
		return 0;
	}

	@Override
	public double div(int a, int b) {
		
		return 0;
	}

	@Override
	public double percentage(int a, int percentage) {
		
		return 0;
	}
	
	class Inner{
		int a;
		int b;
		public String display() {
			return "greeting";
		}
	}
	static class Inner1{
		int a;
		int b;
		public Inner1(){
			System.out.println("from inner1");
		}
		public String display() {
			return "greeting";
		}
	}


}

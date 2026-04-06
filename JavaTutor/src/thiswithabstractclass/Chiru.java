package thiswithabstractclass;

import functionalinterface.Car;

public abstract class Chiru implements Car{
	
	String cinema;
	
	public void setmovie(String cinema) {
		this.cinema = cinema;
	}
	
	public String getmovie() {
		return cinema;
	}

}

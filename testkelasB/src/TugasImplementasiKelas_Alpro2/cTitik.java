package TugasImplementasiKelas_Alpro2;

import java.awt.Point;

public class cTitik {

	private int x;
	private int y;
	
	//default constructor
	public cTitik() {
		this.x = 0;
		this.y = 0;
	}
	
	//parameterize constructor
	public cTitik(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	public void setTitik(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	public int getX() {
		return x;
	}
	
	public int getY() {
		return y;
	}
	
	public cTitik getTitik() {
		return this;
	}
	
	public String kuadran() {
        if (this.x > 0 && this.y > 0) {
            return "1";
        }
		else if (this.x < 0 && this.y > 0){
            return "2";
		}
		else if (this.x < 0 && this.y < 0){
            return "3";
		}
		else if (this.x > 0 && this.y < 0){
            return "4";
		}
		else {
            return "0";
		}
	}
	
	public boolean isSegaris(cTitik T1, cTitik T2, cTitik T3){
		return (T1.y - T2.y) * (T1.x - T3.x) == (T1.y - T3.y) * (T1.x - T2.x);
	} 
	
	public void infoTitik() {
		System.out.println("Titik (" + x + "," + y + ")");
		System.out.println("Kuadran: " + kuadran());
	}
	
	
	

}

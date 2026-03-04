package TugasImplementasiKelas_Alpro2;

public class cGaris extends cTitik{
	
	private double panjang;
	private double gradien;
	
	public cGaris() {
		panjang = 0.0;
		gradien = 0.0;
	}
	
	public cGaris(cTitik A, cTitik B) {
		setGaris(A, B);
	}
	
    private double hitungGradien(cTitik A, cTitik B) {
        if (B.getX() - A.getX() == 0) {
            return Double.POSITIVE_INFINITY;
        }
        return (double) (B.getY() - A.getY()) / (B.getX() - A.getX());
    }

	
	public void setGaris(cTitik A, cTitik B) {
        this.panjang = Math.sqrt(Math.pow(B.getX() - A.getX(), 2) + Math.pow(B.getY() - A.getY(), 2));
        this.gradien = hitungGradien(A, B);
	}
	
    public double getPanjang() {
        return panjang;
    }
    
    public double getGradien() {
        return gradien;
    }
    
    public double derajatKemiringan() {
        return Math.toDegrees(Math.atan(gradien));
    }

    public boolean isTegakLurus(cGaris g) {
        if (this.isVertikal() && g.isHorisontal()) {
            return true;
        } else if (this.isHorisontal() && g.isVertikal()) {
            return true;
        } else {
            return this.gradien * g.gradien == -1;
        }
    }
    
    public boolean isSejajar(cGaris g) {
        return this.gradien == g.gradien;
    }
    
    public boolean isHorisontal() {
        return this.gradien == 0;
    }
    
    public boolean isVertikal() {
        return this.gradien == Double.POSITIVE_INFINITY;
    }
    
    public void infoGaris() {
        System.out.println("Panjang garis : " + panjang);
        System.out.println("Gradien garis : " + gradien);
        System.out.println("Derajat Kemiringan : " + derajatKemiringan() + " degrees");
        
        if (isHorisontal()) {
            System.out.println("Garis ini horisontal.");
        } else if (isVertikal()) {
            System.out.println("Garis ini vertikal.");
        } else {
            System.out.println("Garis ini bukan horisontal atau vertikal.");
        }
    }


}

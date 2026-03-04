package LatihanOOP_KelasB;

public class CLingkaran {

	private double jari_jari;
	private String warna;
	
	public CLingkaran(double jari_jari, String warna) {
		this.jari_jari = jari_jari;
		this.warna = warna;
	}
	
	public void setJari_jari(double jari_jari) {
		this.jari_jari = jari_jari;
	}
	
	public double getJari_jari(){
		return jari_jari;
	}
	public String getWarna() {
		return warna;
	}
	
	public void setWarna(String warna) {
		this.warna = warna;
	}
	
	public double hitungLuas(double jari_jari) {
		return Math.PI * Math.pow(jari_jari, 2);
	}
	
	public double hitungKeliling(double jari_jari) {
		return 2 * Math.PI * jari_jari;
	}
}

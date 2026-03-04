package LatihanOOP_KelasB;

public class CTabung extends CLingkaran{
	private double T;
	

	public CTabung(double jari_jari, String warna) {
		super(jari_jari, warna);
	}

	@Override
	public double hitungLuas(double jari_jari) {
		return super.hitungLuas(jari_jari);
	}
	
	@Override
	public double hitungKeliling(double jari_jari) {
		return super.hitungKeliling(jari_jari);
	}
	
	public double hitungVolume(double jari_jari, double T) {
		return hitungLuas(jari_jari) * T;
	}
}

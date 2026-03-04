package PraktikumAlpro2_Project3;

public class DataMahasiswa {
	private long nrp;
	private String nama;
	
	public DataMahasiswa(long nrp, String nama) {
		this.nama = nama;
		this.nrp = nrp;
	}
	
	public long getNRP() {
		return nrp;
	}
	
	public String getName() {
		return nama;
	}

}

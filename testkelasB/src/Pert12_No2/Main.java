package Pert12_No2;

public class Main {
    public static void main(String[] args) {
    	Mobil[] cars = new Mobil[4];
    	cars[0] = new MobilPribadi();
    	cars[1] = new Ambulance();
    	cars[2] = new MobilPolisi();
    	cars[3] = new Bus();
    	
        for (Mobil car : cars) {
        	System.out.println("==================");
            car.NyalakanMesin();            
            if (car instanceof MobilPribadi) {
                ((MobilPribadi) car).NyalakanAC();
                ((MobilPribadi) car).NyalakanTape();
                ((MobilPribadi) car).NyalakanTV();
            }
            
            if (car instanceof Ambulance) {
                ((Ambulance) car).NyalakanSirine();
                ((Ambulance) car).GantiSuaraSirine(2);
            }
            
            if (car instanceof MobilPolisi) {
                ((MobilPolisi) car).NyalakanSirine();
                ((MobilPolisi) car).GantiSuaraSirine(1);
            }
            
            if (car instanceof Bus) {
                ((Bus) car).NyalakanTape();
                ((Bus) car).NyalakanTV();
                ((Bus) car).NyalakanAC();
                ((Bus) car).TambahPenumpang();
            }
            
            car.TekanGas();
            car.MatikanMesin();
        	System.out.println("==================");
        }    	
    }

}

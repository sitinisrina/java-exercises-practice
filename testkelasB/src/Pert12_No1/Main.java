package Pert12_No1;

public class Main {
	
    public static void main(String[] args) {
        Radio radio = new Radio();
        radio.on();
        radio.gantiChannel(39);
        radio.perbesarVolume();
        radio.perkecilVolume();
        radio.off();

        Televisi tv = new Televisi("LG");
        tv.on();
        tv.gantiChannel(5);
        tv.off();
    }

}

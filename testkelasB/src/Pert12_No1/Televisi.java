package Pert12_No1;

public class Televisi implements InterfaceElektronik, InterfaceChannelRadio{
    private boolean mesin;
    private String merk;
    private boolean listrik;

    public Televisi(String merk) {
        this.merk = merk;
        this.listrik = true;
    }

    @Override
    public void on() {
        mesin = true;
        System.out.println("TV is ON");
    }

    @Override
    public void off() {
        mesin = false;
        System.out.println("TV is OFF");
    }

    @Override
    public void gantiChannel(int c) {
        System.out.println("TV channel changed to: " + c);
    }
}



package Pert12_No1;

public class Radio implements InterfaceChannelTV, InterfaceElektronik{
    private boolean mesin;
    private int volume;

    @Override
    public void on() {
        mesin = true;
        System.out.println("Radio is ON");
    }

    @Override
    public void off() {
        mesin = false;
        System.out.println("Radio is OFF");
    }

    @Override
    public void gantiChannel(int c) {
        System.out.println("Radio channel changed to: " + c);
    }

    public void perbesarVolume() {
        if (mesin) {
            volume++;
            System.out.println("Volume increased to: " + volume);
        }
    }

    public void perkecilVolume() {
        if (mesin && volume > 0) {
            volume--;
            System.out.println("Volume decreased to: " + volume);
        }
    }
}

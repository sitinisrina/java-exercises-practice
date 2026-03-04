package Pert12_No2;

public class Mobil implements InterfaceMobil {
    private boolean mesin = false;

    @Override
    public void NyalakanMesin() {
        mesin = true;
        System.out.println("Mesin dinyalakan");
    }

    @Override
    public void MatikanMesin() {
        mesin = false;
        System.out.println("Mesin dimatikan");
    }

    @Override
    public void TambahkanGergi() {
        if (mesin) {
            System.out.println("Gigi ditambahkan");
        }
    }

    @Override
    public void TurunkanGerigi() {
        if (mesin) {
            System.out.println("Gigi diturunkan");
        }
    }

    @Override
    public void TekanGas() {
        if (mesin) {
            System.out.println("Gas ditekan");
        }
    }

    @Override
    public void TekanRem() {
        if (mesin) {
            System.out.println("Rem ditekan");
        }
    }
}

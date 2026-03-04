package Pert12_No2;

public class Ambulance extends MobilNegara implements InterfaceSirine{
    @Override
    public void NyalakanSirine() {
        System.out.println("Sirine Ambulance dinyalakan");
    }

    @Override
    public void MatikanSirine() {
        System.out.println("Sirine Ambulance dimatikan");
    }

    @Override
    public void GantiSuaraSirine(int jenis) {
        System.out.println("Suara Sirine diganti ke jenis: " + jenis);
    }
}

package Pert12_No2;

public class MobilPolisi extends MobilNegara implements InterfaceSirine{
    @Override
    public void NyalakanSirine() {
        System.out.println("Sirine Polisi dinyalakan");
    }

    @Override
    public void MatikanSirine() {
        System.out.println("Sirine Polisi dimatikan");
    }

    @Override
    public void GantiSuaraSirine(int jenis) {
        System.out.println("Suara Sirine Polisi diganti ke jenis: " + jenis);
    }
}

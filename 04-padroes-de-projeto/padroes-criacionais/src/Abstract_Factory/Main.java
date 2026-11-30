package Abstract_Factory;

public class Main {
    public static void main(String[]Args){
        Company msi = new MsiManufacturer();
        Gpu msiGpu = msi.createGpu();
        Monitor msiMonitor = msi.createMonitor();

        Company asus = new AsusManufacturer();
        Gpu asusGpu = msi.createGpu();
        Monitor asusMonitor = msi.createMonitor();

        msiGpu.assemble();
        msiMonitor.assemble();

        asusGpu.assemble();
        asusMonitor.assemble();

    }
}

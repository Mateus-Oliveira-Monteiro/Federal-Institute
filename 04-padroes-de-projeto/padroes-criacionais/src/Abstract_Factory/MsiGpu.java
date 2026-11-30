package Abstract_Factory;

public class MsiGpu implements Gpu{
    @Override
    public void assemble() {
        System.out.println("Msi Gpu created");
    }
}

package Abstract_Factory;

public class MsiMonitor implements Monitor{

    @Override
    public void assemble() {
        System.out.println("Msi monitor created");
    }
}

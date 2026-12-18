package id.ac.polinema.polimorfisme.zombie;

public class Plant {
    public void doDestroy(Destroyable destroyable) {
        destroyable.destroyed();
    }
}

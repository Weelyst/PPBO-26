package id.ac.polinema.polimorfisme.zombie;

public class MainTugas2 {
    public static void main(String[] args) {
        WalkingZombie wz = new WalkingZombie(100, 1);
        JumpingZombie jz = new JumpingZombie(100, 2);
        Barrier barrier = new Barrier(100);
        Plant plant = new Plant();

        Destroyable[] objects = { wz, jz, barrier };
        for (int i = 0; i < 4; i++) {
            for (Destroyable object : objects) {
                plant.doDestroy(object);
            }
        }

        for (Destroyable object : objects) {
            if (object instanceof Zombie zombie) {
                zombie.heal();
                System.out.println(zombie.getZombieInfo());
            } else if (object instanceof Barrier value) {
                System.out.println(value.getBarrierInfo());
            }
        }
    }
}

package ejercicio3;

import java.util.Random;

public class Computer {

    public int choose() {
        Random random = new Random();
        return random.nextInt(3);
    }
}

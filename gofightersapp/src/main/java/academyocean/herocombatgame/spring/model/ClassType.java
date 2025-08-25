package academyocean.herocombatgame.spring.model;

import java.util.Random;

public enum ClassType {
    Warrior,
    Knight,
    Monk,
    Woods;

    private static final ClassType[] classNames = values();

    private static final Random randomGenerator = new Random();

    public static ClassType randomClassType() {
        return classNames[randomGenerator.nextInt(classNames.length)];
    }
}

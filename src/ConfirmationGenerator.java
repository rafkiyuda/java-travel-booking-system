import java.util.Random;

/**
 * Final utility class for generating unique 6-digit confirmation numbers.
 * Declared final — cannot be subclassed.
 * Private constructor — cannot be instantiated (utility class pattern).
 */
public final class ConfirmationGenerator {

    private static final Random RANDOM = new Random();

    private ConfirmationGenerator() {}

    public static int generate() {
        return 100000 + RANDOM.nextInt(900000);
    }
}

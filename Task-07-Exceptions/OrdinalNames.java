public class OrdinalNames {
    private static final String[] NAMES = {
            "first", "second", "third", "fourth", "fifth",
            "sixth", "seventh", "eighth", "ninth", "tenth"
    };

    public static String of(int index) {
        if (index < NAMES.length) {
            return NAMES[index];
        }
        return (index + 1) + "th";
    }
}
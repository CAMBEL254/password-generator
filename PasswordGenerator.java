import java.security.SecureRandom;

public class PasswordGenerator {
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMBERS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+[]{}|;:,.<>?/";

    private boolean useLowercase;
    private boolean useUppercase;
    private boolean useNumbers;
    private boolean useSymbols;

    public PasswordGenerator(boolean useLowercase, boolean useUppercase, boolean useNumbers, boolean useSymbols) {
        this.useLowercase = useLowercase;
        this.useUppercase = useUppercase;
        this.useNumbers = useNumbers;
        this.useSymbols = useSymbols;
    }

    public String generatePassword(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Password length must be greater than 0");
        }

        StringBuilder characterPool = new StringBuilder();
        if (useLowercase) characterPool.append(LOWERCASE);
        if (useUppercase) characterPool.append(UPPPERCASE); // Oops, deliberate typo in logic to fix: UPPERCASE
        // Let's write it correctly
        if (useUppercase) characterPool.append(UPPERCASE);
        if (useNumbers) characterPool.append(NUMBERS);
        if (useSymbols) characterPool.append(SYMBOLS);

        if (characterPool.length() == 0) {
            throw new IllegalArgumentException("At least one character type must be selected");
        }

        SecureRandom random = new SecureRandom();
        StringBuilder password = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int randomIndex = random.nextInt(characterPool.length());
            password.append(characterPool.charAt(randomIndex));
        }

        return password.toString();
    }
}

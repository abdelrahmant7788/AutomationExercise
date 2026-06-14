package utils;

/**
 * Shared test context for passing data between step definition classes.
 * Uses ThreadLocal for parallel execution safety.
 */
public class TestContext {

    private static ThreadLocal<TestContext> instance = new ThreadLocal<>();

    private String registeredName;
    private String registeredEmail;
    private String registeredPassword;

    private TestContext() {}

    public static TestContext getInstance() {
        if (instance.get() == null) {
            instance.set(new TestContext());
        }
        return instance.get();
    }

    public static void reset() {
        instance.remove();
    }

    /**
     * Generates a unique email address using current timestamp.
     */
    public static String generateUniqueEmail() {
        return "testuser_" + System.currentTimeMillis() + "@test.com";
    }

    /**
     * Generates a unique username using current timestamp.
     */
    public static String generateUniqueName() {
        return "Abdelrahman_" + System.currentTimeMillis();
    }

    // Getters and Setters
    public String getRegisteredName() {
        return registeredName;
    }

    public void setRegisteredName(String registeredName) {
        this.registeredName = registeredName;
    }

    public String getRegisteredEmail() {
        return registeredEmail;
    }

    public void setRegisteredEmail(String registeredEmail) {
        this.registeredEmail = registeredEmail;
    }

    public String getRegisteredPassword() {
        return registeredPassword;
    }

    public void setRegisteredPassword(String registeredPassword) {
        this.registeredPassword = registeredPassword;
    }
}

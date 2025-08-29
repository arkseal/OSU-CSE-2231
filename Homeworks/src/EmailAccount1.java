import components.map.Map;
import components.map.Map1L;

/**
 * Implementation of {@code EmailAccount}.
 *
 * @author Aarush Katta
 *
 */
public final class EmailAccount1 implements EmailAccount {

    /*
     * Private members --------------------------------------------------------
     */

    /**
     * Map to hold the current number for each lastname.
     */
    private static Map<String, Integer> lastNameMap = new Map1L<>();

    /**
     * Student first name.
     */
    private String firstName;

    /**
     * Student last name.
     */
    private String lastName;

    /**
     * Student number.
     */
    private int number;

    /*
     * Constructor ------------------------------------------------------------
     */

    /**
     * Constructor.
     *
     * @param firstName
     *            the first name
     * @param lastName
     *            the last name
     */
    public EmailAccount1(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        String lowerCase = lastName.toLowerCase();
        int num = 1;

        if (lastNameMap.hasKey(lowerCase)) {
            num = lastNameMap.value(lowerCase) + 1;
            lastNameMap.replaceValue(lowerCase, num);
        } else {
            lastNameMap.add(lowerCase, 1);
        }
        this.number = num;
    }

    /*
     * Methods ----------------------------------------------------------------
     */

    @Override
    public String name() {
        return this.firstName + " " + this.lastName;
    }

    @Override
    public String emailAddress() {
        return this.lastName.toLowerCase() + "." + this.number + "@osu.edu";
    }

    @Override
    public String toString() {
        return "Name: " + this.name() + ", Email: " + this.emailAddress();
    }
}

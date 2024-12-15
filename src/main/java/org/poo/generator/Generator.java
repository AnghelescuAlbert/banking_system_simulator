package org.poo.generator;
import org.poo.user.User;

public final class Generator {
    private Generator() {

    }

    /**
     *
     * @param firstName first name of the user
     * @param lastName last name of the user
     * @param email email of the user
     * @return the user
     */
    public static User generateUser(final String firstName, final String lastName,
                                    final String email) {
        return new User.UserBuilder(lastName, firstName, email)
                .build();
    }
}

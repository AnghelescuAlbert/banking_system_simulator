package org.poo.generator;

import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.poo.accounts.*;
import org.poo.user.*;

public class Generator {
    public static User generateUser(String firstName, String lastName, String email) {
        return new User.UserBuilder(lastName, firstName, email)
                .build();
    }
}

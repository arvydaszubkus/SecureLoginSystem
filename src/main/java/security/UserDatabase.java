package security;

import java.util.HashMap;
import java.util.Map;

public class UserDatabase {
    private final Map<String, User> users = new HashMap<>();

    public void register(String username, String password) throws Exception {
        if (users.containsKey(username)) throw new IllegalArgumentException("User already exists!");
        String salt = PasswordUtils.generateSalt();
        String hashedPassword = PasswordUtils.hashPassword(password, salt);
        users.put(username, new User(username, salt, hashedPassword));
        System.out.println("User registered: " + username);
    }

    public boolean authenticate(String username, String password) throws Exception {
        User user = users.get(username);
        if (user == null) return false;
        String hashedInput = PasswordUtils.hashPassword(password, user.getSalt());
        return hashedInput.equals(user.getHashedPassword());
    }
}


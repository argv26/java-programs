package Repository;

import java.util.Map;
import java.util.UUID;
import java.util.HashMap;

import Data.User;

public class UserList {
    private Map<UUID, User> users;

    public UserList() {
        this.users = new HashMap<>(users);
    }

    public User getUserById(String userId) {
        return users.get(UUID.fromString(userId));
    }

    public void addUser(User user) {
        users.put(user.getUserId(), user);
    }
}

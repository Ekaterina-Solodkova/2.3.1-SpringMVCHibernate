package web.dao;

import org.springframework.stereotype.Component;
import web.model.User;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserDAO {
    private static int USERS_COUNT;
    private final List<User> users;
    {
        users = new ArrayList<>();
        users.add(new User(++USERS_COUNT, "Tom", "Smith", 27));
        users.add(new User(++USERS_COUNT, "John", "Williams", 31));
        users.add(new User(++USERS_COUNT, "Elizabeth", "Brown", 22));
        users.add(new User(++USERS_COUNT, "Robert", "Miller", 25));
        users.add(new User(++USERS_COUNT, "Mary", "Davis", 34));
    }

    public List<User> getAllUsers() { return users; }

    public User getUserById(int id) { return users.stream().filter(user -> user.getId() == id).findFirst().orElse(null); }

    public void save(User user) {
        user.setId(++USERS_COUNT);
        users.add(user);
    }

    public void update(int id, User updatedUser) {
        User userToBeUpdated = getUserById(id);
        userToBeUpdated.setName(updatedUser.getName());
    }

    public void delete(int id) {
        users.removeIf(user -> user.getId() == id);
    }
}

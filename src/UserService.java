public class UserService {
    public String getUsername(User user) {
        return user.getName().toUpperCase();
    }
}
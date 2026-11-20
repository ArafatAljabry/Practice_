package challenge.spring.one;

public class UserDatabaseProvider implements UserDataProvider {

    @Override
    public String getUserDetails() {
        return "User data provided!";
    }
}

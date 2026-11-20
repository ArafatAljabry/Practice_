package challenge.spring.one;

public class WebDatabaseProvider implements UserDataProvider {

    @Override
    public String getUserDetails() {
        return"Web user data provided";
    }
}
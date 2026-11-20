package SpringAnnotationExample;

import org.springframework.stereotype.Component;

@Component("UserDatabaseProvider")
public class UserDatabaseProvider implements UserDataProvider {

    @Override
    public String getUserDetails() {
        return "User data provided!";
    }
}

package SpringAnnotationExample;
import org.springframework.stereotype.Component;

@Component("WebDatabaseProvider")
public class WebDatabaseProvider implements UserDataProvider {

    @Override
    public String getUserDetails() {
        return"Web user data provided";
    }
}
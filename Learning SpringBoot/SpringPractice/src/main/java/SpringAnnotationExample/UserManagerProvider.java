package SpringAnnotationExample;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("UserManagerProvider")
public class UserManagerProvider {
    @Autowired
    private UserDataProvider userDataProvider;

    public String getUserInfo(){
        return userDataProvider.getUserDetails();
    }
}

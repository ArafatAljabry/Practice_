package challenge.spring.one;

public class UserManagerProvider {
    private final UserDataProvider userDataProvider;

    public UserManagerProvider(UserDataProvider userDataProvider) {
        this.userDataProvider = userDataProvider;
    }

    public String getUserInfo(){
        return userDataProvider.getUserDetails();
    }
}

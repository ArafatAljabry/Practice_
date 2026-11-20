package SpringAnnotationExample;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application{

    public static void main(String[] args){
    ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
    UserManagerProvider userManagerProvider = (UserManagerProvider) context.getBean("UserManagerProvider");
    UserManagerProvider webManagerProvider = (UserManagerProvider) context.getBean("WebManagerProvider");

    System.out.println(userManagerProvider.getUserInfo());
    System.out.println(webManagerProvider.getUserInfo());

    }
}

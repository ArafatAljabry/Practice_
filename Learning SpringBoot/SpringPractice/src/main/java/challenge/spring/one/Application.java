package challenge.spring.one;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Application{

    public static void main(String[] args){
    ApplicationContext context = new ClassPathXmlApplicationContext("ChallengeOne.xml");
    UserManagerProvider userManagerProvider = (UserManagerProvider) context.getBean("UserManagerProvider");
    UserManagerProvider webManagerProvider = (UserManagerProvider) context.getBean("WebManagerProvider");

    System.out.println(userManagerProvider.getUserInfo());
    System.out.println(webManagerProvider.getUserInfo());

    }
}

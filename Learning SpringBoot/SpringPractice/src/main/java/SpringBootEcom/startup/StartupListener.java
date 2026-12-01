package SpringBootEcom.startup;

import org.springframework.boot.web.server.context.WebServerInitializedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;


@Component
public class StartupListener {

    @EventListener
    public void onApplicationEvent(WebServerInitializedEvent event){
        int port = event.getWebServer().getPort();

        String address = event.getApplicationContext()
                .getEnvironment()
                .getProperty("server.address");

        String contextPath = event.getApplicationContext()
                .getEnvironment()
                .getProperty("server.servlet.context-path", "");

        String url = (address != null ? address : "localhost") + ":" + port + contextPath;

        System.out.println("--------------------------------------------------------------------");
        System.out.println("Application started!");
        System.out.println("URL: http://" + url);
        System.out.println("PORT: " + port);
        System.out.println("--------------------------------------------------------------------");

    }
}

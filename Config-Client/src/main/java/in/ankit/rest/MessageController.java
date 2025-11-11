package in.ankit.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RefreshScope
public class MessageController {
    /*Access successfully because "spring.application.name" and ".properties" file matches.*/
    @Value("${user.message:Config Server not working!!}")
    private String userMessage;
    
    /*application.properties file matches from any client service.*/
    @Value("${spring.datasource.username:Config Server not working!!}")
    private String username;
    
    /*Access denied because "spring.application.name" and ".properties" file doesn't match.*/
    @Value("${product.message:Config Server not working!!}")
    private String prouctMessage;

    @GetMapping("/message")
    public String getMessage() {
        return username +", "+ userMessage + " "+prouctMessage;
    }
}

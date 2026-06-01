package vicry.spring.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import vicry.spring.core.listener.LoginAgainSuccesListener;
import vicry.spring.core.listener.LoginSuccesListener;
import vicry.spring.core.listener.UserListener;
import vicry.spring.core.service.UserService;

public class EventListenerTest {

    private ConfigurableApplicationContext applicationContext;

    @Configuration
    @Import({
            UserService.class,
            LoginSuccesListener.class,
            LoginAgainSuccesListener.class,
            UserListener.class
    })
    private static class EventListenerConfiguration{

    }

    @BeforeEach
    void setUp() {
        applicationContext = new AnnotationConfigApplicationContext(EventListenerConfiguration.class);
        applicationContext.registerShutdownHook();
    }

    @Test
    void testEventListener(){
        UserService userService = applicationContext.getBean(UserService.class);

        userService.login("vicry","vicry");
        userService.login("vicry","salah");
        userService.login("fahreza","salah");
    }
}

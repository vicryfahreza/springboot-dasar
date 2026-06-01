package vicry.spring.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import vicry.spring.core.service.AuthService;

public class AwareTest {

    private ConfigurableApplicationContext applicationContext;

    @Configuration
    @Import({
            AuthService.class
    })
    private static class AwareConfiguration{}

    @BeforeEach
    void setUp() {
        applicationContext = new AnnotationConfigApplicationContext(AwareConfiguration.class);
        applicationContext.registerShutdownHook();
    }

    @Test
    void testAware(){
        AuthService authService = applicationContext.getBean(AuthService.class);

        Assertions.assertSame(applicationContext, authService.getApplicationContext());
        Assertions.assertNotNull(authService.getApplicationContext());
        Assertions.assertEquals("vicry.spring.core.service.AuthService", authService.getBeanName());
    }
}

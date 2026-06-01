package vicry.spring.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import vicry.spring.core.data.Car;
import vicry.spring.core.processor.IdGeneratorBeanPostProcessor;
import vicry.spring.core.processor.PrefixIdGeneratorBeanPostProcessor;

public class OrderedTest {

    private ConfigurableApplicationContext applicationContext;

    @Configuration
    @Import({
            IdGeneratorBeanPostProcessor.class,
            PrefixIdGeneratorBeanPostProcessor.class,
            Car.class
    })
    public static class OrderedConfiguration{

    }

    @BeforeEach
    void setUp() {
        applicationContext = new AnnotationConfigApplicationContext(OrderedConfiguration.class);
        applicationContext.registerShutdownHook();
    }

    @Test
    void testOrdered(){
        Car car = applicationContext.getBean(Car.class);
        Assertions.assertNotNull(car.getId());
        Assertions.assertTrue(car.getId().startsWith("VIC-"));
        System.out.println(car.getId());
    }
}

package vicry.spring.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import vicry.spring.core.data.Foo;
import vicry.spring.core.processor.FooBeanFactoryPostProcessor;

public class BeanFactoryPostProcessorTest {

    private ConfigurableApplicationContext applicationContext;

    @Configuration
    @Import({
            FooBeanFactoryPostProcessor.class
    })
    private static class BeanFactoryPostProcessorConfiguration{}

    @BeforeEach
    void setUp() {
        applicationContext = new AnnotationConfigApplicationContext(BeanFactoryPostProcessorConfiguration.class);
        applicationContext.registerShutdownHook();
    }

    @Test
    void testBeanFactoryPostProcessor(){
        Foo foo = applicationContext.getBean(Foo.class);
        Assertions.assertNotNull(foo);
    }

}

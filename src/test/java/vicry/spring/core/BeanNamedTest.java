package vicry.spring.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import vicry.spring.core.data.Foo;

public class BeanNamedTest {
    private ApplicationContext applicationContext;

    @BeforeEach
    void setUp() {
        applicationContext = new AnnotationConfigApplicationContext(BeanNamedConfiguration.class);
    }

    @Test
    void beanNamedTest() {
        Foo foo = applicationContext.getBean(Foo.class);

        Foo fooFirst = applicationContext.getBean("FooFirst", Foo.class);
        Foo fooSecond = applicationContext.getBean("FooSecond", Foo.class);

        Assertions.assertEquals(foo,fooFirst);
        Assertions.assertNotSame(fooFirst,fooSecond);
    }
}

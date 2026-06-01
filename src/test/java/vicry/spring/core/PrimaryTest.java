package vicry.spring.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import vicry.spring.core.data.Foo;

public class PrimaryTest {

    @Test
    void getPrimaryBean() {
        ApplicationContext context = new AnnotationConfigApplicationContext(PrimaryConfiguration.class);

        Foo foo = context.getBean(Foo.class);
        Foo foo1 = context.getBean("foo1", Foo.class);

        // Cara set variable dari dengan satu line
        //context.getBean("foo2",Foo.class).var

        Assertions.assertSame(foo,foo1);
    }
}

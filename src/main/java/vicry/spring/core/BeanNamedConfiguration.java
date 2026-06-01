package vicry.spring.core;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import vicry.spring.core.data.Foo;

public class BeanNamedConfiguration {
    @Primary
    @Bean(name = "FooFirst")
    public Foo foo1() {
        return new Foo();
    }

    @Bean(name = "FooSecond")
    public Foo foo2() {
        return new Foo();
    }
}

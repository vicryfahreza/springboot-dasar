package vicry.spring.core;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Lazy;
import vicry.spring.core.data.Bar;
import vicry.spring.core.data.Foo;

@Slf4j
@Configuration
public class DependsOnConfiguration {

    @Lazy
    @Bean
    @DependsOn({
            "bar"
    })
    public Foo foo(){
        log.info("Create a New Foo");
        return new Foo();
    }

    @Bean
    public Bar bar(){
        log.info("Create a New Bar");
        return new Bar();
    }
}

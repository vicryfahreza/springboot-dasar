package vicry.spring.core;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import vicry.spring.core.configuration.BarConfiguration;
import vicry.spring.core.configuration.FooConfiguration;

@Configuration
@Import( value = {
    FooConfiguration.class,
    BarConfiguration.class
})
public class MainConfiguration {

}

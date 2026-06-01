package vicry.spring.core;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import vicry.spring.core.data.MultiFoo;

@Configuration
@ComponentScan(basePackages = {
        "vicry.spring.core.service",
        "vicry.spring.core.repository",
        "vicry.spring.core.configuration"
})
@Import(MultiFoo.class)
public class ComponentConfiguration {
}

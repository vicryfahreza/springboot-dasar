package vicry.spring.core;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import vicry.spring.core.service.MerchantServiceImpl;

@Configuration
@Import({MerchantServiceImpl.class})
public class InheritanceConfiguration {
}

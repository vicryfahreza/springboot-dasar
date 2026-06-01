package vicry.spring.core.listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;
import vicry.spring.core.event.LoginSuccessEvent;

@Component
@Slf4j
public class LoginSuccesListener implements ApplicationListener<LoginSuccessEvent> {
    @Override
    public void onApplicationEvent(LoginSuccessEvent event) {
        log.info("Success Login for User {}", event.getUser());
    }
}

package vicry.spring.core.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;
import vicry.spring.core.data.User;

public class LoginSuccessEvent extends ApplicationEvent {

    @Getter
    private User user;

    public LoginSuccessEvent(User user){
        super(user);
        this.user = user;
    }

}

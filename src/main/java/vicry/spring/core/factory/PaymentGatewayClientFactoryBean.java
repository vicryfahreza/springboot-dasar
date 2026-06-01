package vicry.spring.core.factory;


import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.stereotype.Component;
import vicry.spring.core.client.PaymentGatewayClient;

@Component("paymentGatewayClient")
public class PaymentGatewayClientFactoryBean implements FactoryBean<PaymentGatewayClient> {
    // Disini bisa ditambahkan constructor dependency injection, field-based atau setter getter DI juga bisa


    @Override
    public @Nullable PaymentGatewayClient getObject() throws Exception {
        PaymentGatewayClient client = new PaymentGatewayClient();
        client.setEndPoint("https://example.com");
        client.setPrivateKey("private");
        client.setPublicKey("public");
        return client;
    }

    @Override
    public @Nullable Class<?> getObjectType() {
        return PaymentGatewayClient.class;
    }
}

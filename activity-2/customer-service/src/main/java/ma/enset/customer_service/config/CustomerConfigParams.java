package ma.enset.customer_service.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

// Values from config-repo/customer-service.properties. A mutable class (not a record) so that
// POST /actuator/refresh can rebind the new values in place.
@Data
@ConfigurationProperties(prefix = "customer.params")
public class CustomerConfigParams {
    private int x;
    private int y;
}

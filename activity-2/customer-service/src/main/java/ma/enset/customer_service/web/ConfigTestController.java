package ma.enset.customer_service.web;

import ma.enset.customer_service.config.CustomerConfigParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

// Shows the configuration received from config-service. @RefreshScope: @Value fields are re-read after
// POST /actuator/refresh, so edits in config-repo apply without restarting the service.
@RestController
@RefreshScope
public class ConfigTestController {

    @Value("${global.params.p1:0}")
    private int p1;
    @Value("${global.params.p2:0}")
    private int p2;

    private final CustomerConfigParams customerConfigParams;

    public ConfigTestController(CustomerConfigParams customerConfigParams) {
        this.customerConfigParams = customerConfigParams;
    }

    @GetMapping("/config-test")
    public Map<String, Object> configTest() {
        return Map.of("p1", p1, "p2", p2, "customerParams", customerConfigParams);
    }
}

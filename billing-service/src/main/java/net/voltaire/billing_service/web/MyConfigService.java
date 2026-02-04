package net.voltaire.billing_service.web;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "token")
@Data
public class MyConfigService {
    private long accessTokenTimeout;
    private long refreshTokenTimeout;
}

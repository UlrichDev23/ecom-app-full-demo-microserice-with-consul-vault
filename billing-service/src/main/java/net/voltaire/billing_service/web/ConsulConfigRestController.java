package net.voltaire.billing_service.web;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
//@RefreshScope
public class ConsulConfigRestController {
    @Autowired
    private MyConfigService myConfigService;
    @Autowired
    private MyVaultConfig myVaultConfig;

   // @Value("${token.accessTokenTimeout}")
    //private long accessTokenTimeout;
   // @Value("${token.refreshTokenTimeout}")
   // private long refreshTokenTimeout;

    @GetMapping("/configuration")
    public Map<String, Object> configValue(){
        return Map.of("myConfigService", myConfigService, "myVaultConfig", myVaultConfig);
    }
}


package com.deloitte.its.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
/**
 * Represents RestTemplateConfig.
 */
public class RestTemplateConfig {
    
    @Bean
    /**
     * Executes restTemplate.
     * @return result
     */
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}

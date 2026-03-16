
package com.deloitte.its.config;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
/**
 * Represents ModelMapperConfig.
 */
public class ModelMapperConfig {
    
    @Bean
    /**
     * Executes modelMapper.
     * @return result
     */
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        
        modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT)
                .setSkipNullEnabled(true);
        
        return modelMapper;
    }
}

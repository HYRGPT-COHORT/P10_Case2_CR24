
package com.deloitte.its.config;

import org.modelmapper.ModelMapper;
import org.modelmapper.config.Configuration.AccessLevel;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.deloitte.its.dto.UserResponseDTO;
import com.deloitte.its.entity.User;
import com.deloitte.its.enums.UserRole;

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
        ModelMapper mapper = new ModelMapper();
        
        // Basic configuration
        mapper.getConfiguration()
              .setFieldMatchingEnabled(true)
              .setFieldAccessLevel(org.modelmapper.config.Configuration.AccessLevel.PRIVATE)
              .setSkipNullEnabled(true);
        
        // ✅ Custom mapping for User → UserResponseDTO
        mapper.createTypeMap(User.class, UserResponseDTO.class)
              .addMappings(m -> m.using(ctx -> {
                  UserRole role = (UserRole) ctx.getSource();
                  return role != null ? role.name() : null;
              }).map(User::getRole, UserResponseDTO::setRole));
        
        return mapper;
        
    }
    
}

package com.devtalles.cv_springboot.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

@Configuration 
@PropertySources ({
        @PropertySource ("classpath:message.properties")
})
public class MessagePropertiesConfig {

}

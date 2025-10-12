package org.ServicioFrontEnd.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.lang.NonNull;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(@NonNull ResourceHandlerRegistry registry) {
        // Expose classpath:/static/ under the /static/ path so templates that
        // reference ../../static/... can load CSS/JS/images as expected.
        registry.addResourceHandler("/static/**")
                .addResourceLocations("classpath:/static/");
    }
}


package com.vinsup.fms;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")   // Allow all API endpoints
                        .allowedOrigins("http://192.168.1.40:5173", "http://localhost:5173" )  // Frontend URL
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        .allowedHeaders("*");
                       // .allowCredentials(true);  // If you use cookies or sessions
            }
        };
    }
} 


/*
package com.vinsup.fms;
=======
>>>>>>> dcc32ca6b5c4fc607e4526dae3580bc04750183f

        /*
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

<<<<<<< HEAD

=======
>>>>>>> dcc32ca6b5c4fc607e4526dae3580bc04750183f
@Configuration
public class CorsConfig {

    @Value("${cors.allowed-origins}")
    private String allowedOrigins;

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins(allowedOrigins)
                        .allowedMethods("GET","POST","PUT","DELETE","OPTIONS")
                        .allowCredentials(true);
            }
        };
    }
}
<<<<<<< HEAD
/*
=======


>>>>>>> dcc32ca6b5c4fc607e4526dae3580bc04750183f



@Configuration
public class CorsConfig {
    @Bean
    public WebMvcConfigurer corsConfigurer(@Value("${cors.allowed-origins}") String origins) {
        return new WebMvcConfigurer(){
            @Override
            public void addCorsMappings(CorsRegistry registry){
                registry.addMapping("/**").allowedOrigins(origins.split(",")).allowCredentials(true)
                        .allowedMethods("GET","POST","PUT","DELETE");
            }
        };
    }
}*/



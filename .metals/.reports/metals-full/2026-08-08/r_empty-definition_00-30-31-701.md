error id: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/config/CorsConfig.java:org/springframework/web/servlet/config/annotation/WebMvcConfigurer#
file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/config/CorsConfig.java
empty definition using pc, found symbol in pc: org/springframework/web/servlet/config/annotation/WebMvcConfigurer#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 297
uri: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/config/CorsConfig.java
text:
```scala

package IgoraDIOUF.gestionmotos.commune.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.@@WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {

        return new WebMvcConfigurer() {

            @Override
            public void addCorsMappings(CorsRegistry registry) {

                registry.addMapping("/**")
                        .allowedOrigins("http://localhost:4200")
                        .allowedMethods(
                                "GET",
                                "POST",
                                "PUT",
                                "DELETE"
                        )
                        .allowedHeaders("*");
            }
        };
    }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: org/springframework/web/servlet/config/annotation/WebMvcConfigurer#
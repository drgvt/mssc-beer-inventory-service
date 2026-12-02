/*
 * Код изменен - Класс WebSecurityConfigurerAdapter был полностью удалён в
 * Spring Security 6 (начиная со Spring Boot 3.0), поэтому теперь настройка
 * безопасности выполняется через бин SecurityFilterChain
 *
 * Этот конфигурационный класс настраивает Spring Security для inventory-service в
 * современном синтаксисе Spring Boot 3: он отключает CSRF-защиту (для удобства работы REST API),
 * требует обязательной аутентификации для абсолютно любого входящего HTTP-запроса и включает
 * базовую аутентификацию по логину и паролю (HTTP Basic Auth).
 */
package guru.sfg.beer.inventory.service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Created by jt on 5/16/20.
 */
@Configuration
public class WebSecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}

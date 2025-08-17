package com.firstProject.journalApplication.config;

import com.firstProject.journalApplication.implementJwt.ImplementJwtByRemovingHttpBasicAuthentication;
import com.firstProject.journalApplication.services.LoadUserByUsernameFromDbImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class URLSecurity {

    @Autowired
    private LoadUserByUsernameFromDbImplementation loadUserByUsernameFromDbImplementationReference;

    @Autowired
    private ImplementJwtByRemovingHttpBasicAuthentication implementJwtByRemovingHttpBasicAuthenticationReference;

    @Bean
    public SecurityFilterChain secureHttpRequestsByChainOfConditions(HttpSecurity httpSecurityReference) throws Exception{
////        With the help of httpSecurityReference we can apply many security conditions to a particular client request to the server. Like whether is user is authenticated or not & also whether that user is having permission to access that URL or not.
        return httpSecurityReference.authorizeHttpRequests(
                clientRequest -> clientRequest.requestMatchers("/journal/**", "/user/**") // secure this "/journal" & "/user" endpoints
                        .authenticated()
                        .requestMatchers("/admin/**").hasRole("ADMIN") // Secure this "/admin" endpoint having role as "Admin"
                        .anyRequest().permitAll() // Allow other requests to go normally

        )
//                .httpBasic(Customizer.withDefaults()) // This line means --> Enable HTTP Basic Authentication with the default Spring Security settings.
//                Since we are implementing JWT token therefore we will remove this basic authentication by using userName & password
                .csrf(AbstractHttpConfigurer::disable)
                .addFilterBefore(implementJwtByRemovingHttpBasicAuthenticationReference, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

//    Q. What is Cross-site Request Forgery (CSRF)? Why it is disabled?
//    1. Suppose, You’re logged into your bank account in one browser tab.
//
//    2. In another tab, you visit a shady website.
//
//    3. That shady site secretly sends a request to your bank saying:
//          "Transfer ₹10,000 to hacker’s account"
//
//    4. Because you’re already logged in, your bank thinks it’s you and processes it.

//    --> It is disabled mainly during the development or Testing phase in Postman because it makes testing & development easier.

    public void configureGlobal(AuthenticationManagerBuilder authenticationManagerReference) throws Exception{
//       Q. What does Authentication Manager do?
//        --> Here, you’re telling Spring Security how it should verify people when they try to log in.
        authenticationManagerReference.userDetailsService(loadUserByUsernameFromDbImplementationReference).passwordEncoder(passwordEncoder());
//        Q. What does userDetailsService do?
//        --> When someone logs in, go ask this person (loadUserByUsernameFromDbImplementationReference) to get their ID card from the database.
//        & .passwordEncoder means --> And when you check the password, use this password checking machine.
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
//        convert the plain text password into a hashed form
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration auth) throws Exception {
        return auth.getAuthenticationManager();
    }
}

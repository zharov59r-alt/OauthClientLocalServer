package OauthClientLocalServer.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.registration.InMemoryClientRegistrationRepository;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.core.oidc.IdTokenClaimNames;
import org.springframework.security.oauth2.core.oidc.OidcScopes;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class Config {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .oauth2Login(Customizer.withDefaults())
                .authorizeHttpRequests(c -> c.anyRequest().authenticated())
                .build();
    }
    @Bean
    public ClientRegistrationRepository clientRegistrationRepository() {

        ClientRegistration customClientRegistration = ClientRegistration
                .withRegistrationId("my_authorization_server")
                .clientId("client")
                .clientSecret("secret")
                .clientName("Custom")
                .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
                .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
                .redirectUri("http://localhost:8080/login/oauth2/code/my_authorization_server")
                .authorizationUri("http://127.0.0.1:7070/oauth2/authorize")
                .tokenUri("http://127.0.0.1:7070/oauth2/token")
                .userInfoUri("http://127.0.0.1:7070/userinfo")
                .jwkSetUri("http://127.0.0.1:7070/oauth2/jwks")
                .userNameAttributeName(IdTokenClaimNames.SUB)
                .scope(OidcScopes.OPENID)
                .build();

        return new InMemoryClientRegistrationRepository(customClientRegistration);

    }

}

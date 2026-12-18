package org.oxerr.spring.security.wechat.samples.helloworld;

import org.oxerr.spring.security.wechat.config.annotation.web.configurers.WeChatLoginConfigurer;
import org.oxerr.spring.security.wechat.core.userdetails.WeChatUserDetailsService;
import org.oxerr.spring.security.wechat.web.authentication.WeChatService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

	private final WeChatService weChatService;

	private final WeChatUserDetailsService weChatUserDetailsService;

	public SecurityConfiguration(WeChatService weChatService,
			WeChatUserDetailsService weChatUserDetailsService) {
		this.weChatService = weChatService;
		this.weChatUserDetailsService = weChatUserDetailsService;
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
			.authorizeHttpRequests(authorize -> authorize
				.anyRequest().permitAll())
			.formLogin(form -> form.permitAll())
			.apply(new WeChatLoginConfigurer<>(weChatService, weChatUserDetailsService))
				.loginProcessingUrl("/login")
				.permitAll();

		return http.build();
	}

}

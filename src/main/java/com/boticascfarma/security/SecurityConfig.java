package com.boticascfarma.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.boticascfarma.service.impl.EmpleadoServiceImpl;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

	@Autowired
	private EmpleadoServiceImpl empleadoServiceImpl;
	
	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {
		auth.userDetailsService(empleadoServiceImpl);
		auth.authenticationProvider(daoAuthenticationProvider());
	}

	@Override
	protected void configure(HttpSecurity http) throws Exception {
		http.authorizeRequests()
			.antMatchers("/", "/login").permitAll()
			.antMatchers("/categoria/**").access("hasRole('ADMIN_SYSTEM') or hasRole('WAREHOUSE')")
			.antMatchers("/marca/**").access("hasRole('ADMIN_SYSTEM') or hasRole('WAREHOUSE')")
			.antMatchers("/producto/**").access("hasRole('ADMIN_SYSTEM') or hasRole('WAREHOUSE')")
			.antMatchers("/sintoma/**").access("hasRole('ADMIN_SYSTEM') or hasRole('WAREHOUSE')")
			.antMatchers("/subcategoria/**").access("hasRole('ADMIN_SYSTEM') or hasRole('WAREHOUSE')")
			.antMatchers("/empleado/**").access("hasRole('ADMIN_SYSTEM') or hasRole('ADMIN_USER')")
			.antMatchers("/cargo/**").access("hasRole('ADMIN_SYSTEM') or hasRole('ADMIN_USER')")
			.antMatchers("/sede/**").access("hasRole('ADMIN_SYSTEM') or hasRole('ADMIN_CONFIG')")
			.antMatchers("/tipo-comprobante/**").access("hasRole('ADMIN_SYSTEM') or hasRole('ADMIN_CONFIG')")
			.antMatchers("/tipo-entrega/**").access("hasRole('ADMIN_SYSTEM') or hasRole('ADMIN_CONFIG')")
			.antMatchers("/tipo-pago/**").access("hasRole('ADMIN_SYSTEM') or hasRole('ADMIN_CONFIG')")
			.antMatchers("/pedido","/pedido/**").access("hasRole('ADMIN_SYSTEM') or hasRole('ORDER')")
			.antMatchers("/dashboard").access("hasRole('ADMIN_SYSTEM') or hasRole('REPORT')")
			.antMatchers("/reporte","/reporte/**").access("hasRole('ADMIN_SYSTEM') or hasRole('REPORT')")
			.antMatchers("/cuenta","/cuenta/**").authenticated();

		http.authorizeRequests().and().formLogin().loginPage("/login").permitAll()
			.usernameParameter("usuario").passwordParameter("contrasena").defaultSuccessUrl("/cuenta")
			.failureUrl("/login?error");
	
		http.rememberMe().key("uniqueAndSecret").rememberMeParameter("chkRemenber")
			.tokenValiditySeconds(28800)
			.and().logout().permitAll().logoutUrl("/logout")
			.deleteCookies("JSESSIONID","remember-me").clearAuthentication(true).invalidateHttpSession(true);
	
		http.authorizeRequests().and()
	    	.exceptionHandling().accessDeniedPage("/login?denied");
	}

	@Bean
	public BCryptPasswordEncoder bCryptPasswordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public DaoAuthenticationProvider daoAuthenticationProvider() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
		provider.setUserDetailsService(empleadoServiceImpl);
		provider.setPasswordEncoder(bCryptPasswordEncoder());
		return provider;
	}
}

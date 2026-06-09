package com.veterinaria.jwtapp.config;

import com.veterinaria.jwtapp.model.Persona;
import com.veterinaria.jwtapp.repository.PersonaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class PasswordEncoderScript {

	private final PersonaRepository personaRepository;
	private final PasswordEncoder passwordEncoder;

	public PasswordEncoderScript(PersonaRepository personaRepository, PasswordEncoder passwordEncoder) {
		this.personaRepository = personaRepository;
		this.passwordEncoder = passwordEncoder;
	}

	public void encodePasswords() {
		List<Persona> personas = personaRepository.findAll();
		for (Persona persona : personas) {
			String password = persona.getPassword();
			if (!password.startsWith("$2a$")) {
				String passwordEncriptada = passwordEncoder.encode(password);
				persona.setPassword(passwordEncriptada);
				personaRepository.save(persona);
			}
		}
		System.out.println("********************************************************");
		System.out.println(">>> Contraseñas encriptadas correctamente.");
		System.out.println("********************************************************");
	}

	@Bean
	public CommandLineRunner runOnStartup() {
		return args -> encodePasswords();
	}
}
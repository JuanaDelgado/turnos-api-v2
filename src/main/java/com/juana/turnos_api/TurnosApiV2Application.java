package com.juana.turnos_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class TurnosApiV2Application {

	static {
		TimeZone.setDefault(TimeZone.getTimeZone("America/Argentina/Buenos_Aires"));
	}
	public static void main(String[] args) {
		SpringApplication.run(TurnosApiV2Application.class, args);
	}

}

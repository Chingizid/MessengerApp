package com.somename.messenger1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@SpringBootApplication
public class Messenger1Application {

	public static void main(String[] args) {
		SpringApplication.run(Messenger1Application.class, args);
		String url = "jdbc:postgresql://localhost:5432/mess_db?serverTimezone=Europe/Moscow&useSSL=false";
        String username = "postgres";
        String password = "ms5Ag73#le";
        System.out.println("Connecting...");

        try (Connection connection = DriverManager.getConnection(url, username, password)) {
            System.out.println("Connection successful!");
        } catch (SQLException e) {
            System.out.println("Connection failed!");
            e.printStackTrace();
        }
	}
}

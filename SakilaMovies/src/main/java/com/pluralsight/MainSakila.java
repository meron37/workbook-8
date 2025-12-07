package com.pluralsight;

import javax.sql.DataSource;
import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try (Connection connection = DataSourceFactory.getDataSource().getConnection()) {

            //  Ask for last name
            System.out.print("Enter an actor's last name: ");
            String lastName = scanner.nextLine();

            String actorSearchSql =
                    "SELECT actor_id, first_name, last_name FROM actor WHERE last_name = ?";

            try (PreparedStatement stmt = connection.prepareStatement(actorSearchSql)) {
                stmt.setString(1, lastName);

                try (ResultSet results = stmt.executeQuery()) {

                    // Check if actor exists
                    if (results.next()) {
                        System.out.println("\nActors with last name '" + lastName + "':");

                        do {
                            int id = results.getInt("actor_id");
                            String first = results.getString("first_name");
                            String last = results.getString("last_name");

                            System.out.println(id + " - " + first + " " + last);
                        }
                        while (results.next());
                    }
                    else {
                        System.out.println("No actors found with that last name.");
                        return;
                    }
                }
            }

            ///  Ask for full name
            System.out.print("\nEnter FIRST name of actor: ");
            String firstName = scanner.nextLine();

            System.out.print("Enter LAST name of actor: ");
            String ln = scanner.nextLine();

            String filmsSql =
                    "SELECT f.title " +
                            "FROM film f " +
                            "JOIN film_actor fa ON f.film_id = fa.film_id " +
                            "JOIN actor a ON a.actor_id = fa.actor_id " +
                            "WHERE a.first_name = ? AND a.last_name = ?";

            try (PreparedStatement stmt = connection.prepareStatement(filmsSql)) {
                stmt.setString(1, firstName);
                stmt.setString(2, ln);

                try (ResultSet results = stmt.executeQuery()) {

                    if (results.next()) {
                        System.out.println("\nMovies starring " + firstName + " " + ln + ":");

                        do {
                            System.out.println("- " + results.getString("title"));
                        }
                        while (results.next());
                    }
                    else {
                        System.out.println("That actor exists but has no movies listed.");
                    }
                }
            }
//
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}




// ================================= Sakila Movies Pt. 2 ===================


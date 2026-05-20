// Alvin Erngren | main med olika val så att man kan ta bort och lägga till böcker/tidningar och hämta de från servern

package com.projekt2;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;

import kong.unirest.Unirest;
import kong.unirest.HttpResponse;
import kong.unirest.UnirestException;

import java.nio.file.*;
import java.io.IOException;

import java.util.ArrayList;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Gson gson = new Gson(); // Översätter data | json -> gson
        

        Scanner input = new Scanner(System.in);

        ArrayList<Book> books = new ArrayList<>();

        ArrayList<Magazine> magazines = new ArrayList<>();

        Unirest.delete("http://10.151.168.5:3125/books/YLa3Ryo60f0")
                .asString();

        while (true) {
            // Start meny
            System.out.println("""
                    ------Library------
                    (1) Hämta & visa böcker
                    (2) Hämta & visa tidningar
                    (3) Lägg till bok
                    (4) Lägg till tidning
                    (5) Ta bort saker
                    (6) Avsluta
                    """);
            int val = Integer.parseInt(input.nextLine());

            if (val > 6 || val < 1) { // Felmeddelande om användaren inte skriver in en siffra 1-6
                System.out.println("Var god ange en giltig sifra (1-6)");
                System.out.println("");
            } else if (val == 1) { // Hämtar och visar böcker
                System.out.println("Hämtar böcker...");
                try {
                    // Hämtar böcker
                    HttpResponse<String> response = Unirest.get("http://10.151.168.5:3125/books").asString();
                    Type listType = new TypeToken<ArrayList<Book>>() {
                    }.getType();

                    books = gson.fromJson(response.getBody(), listType);

                    // Visar böcker
                    for (Book book : books) {
                        // Skriver ut info om böckerna
                        System.out.println("(Id: " + book.id + ") - " + book.title + " - " + book.author +
                                " - " + book.genre + " - (s." + book.pages + ")" + " [Available: " + book.isAvailable
                                + "]");
                    }
                } catch (UnirestException e) {
                    // Felmedelande om den inte lyckas hämta böckerna från servern
                    System.out.println("Misslyckades hämta böcker!");
                }
            } else if (val == 2) { // Hämtar och visar tidningar
                System.out.println("Hämtar tidningar...");
                try {
                    // Hämtar tidningar
                    HttpResponse<String> response = Unirest.get("http://10.151.168.5:3125/magazines").asString();
                    Type listType = new TypeToken<ArrayList<Magazine>>() {
                    }.getType();

                    magazines = gson.fromJson(response.getBody(), listType);

                    // Visar tidningar
                    for (Magazine magazine : magazines) {
                        System.out.println("(Id: " + magazine.id + ") - " + magazine.title + " - " + magazine.category +
                                " - Published: " + magazine.publishedYear + " - No." + magazine.issueNumber
                                + " - [Available: " +
                                magazine.isAvailable + "]");
                    }
                } catch (UnirestException e) {
                    // Felmedelande om den inte lyckas hämta tidningarna från servern
                    System.out.println("Misslyckades hämta tidningar");
                }
            } else if (val == 3) {

                int nextId = books.size() +1;

                System.out.println("Title:");
                String title = input.nextLine();

                System.out.println("Author:");
                String author = input.nextLine();

                System.out.println("Genre: ");
                String genre = input.nextLine();

                System.out.println("Pages:");
                int pages = Integer.parseInt(input.nextLine());

                Book newBook = new Book(
                        String.valueOf(nextId),
                        title,
                        author,
                        genre,
                        pages,
                        true);

                try {
                    Unirest.post("http://10.151.168.5:3125/books")
                            .header("Content-Type", "application/json")
                            .body(gson.toJson(newBook))
                            .asString();
                    System.out.println("Ny bok tillagd! [" + newBook.title + "]");
                } catch (UnirestException e) {
                    System.out.println("Kunde inte lägga till ny bok: " + newBook.title);
                }

            } else if (val == 4) {
                int nextId = magazines.size() +1;

                System.out.println("Title:");
                String title = input.nextLine();

                System.out.println("Issuenumber:");
                int issueNumber = Integer.parseInt(input.nextLine());

                System.out.println("Category: ");
                String category = input.nextLine();

                System.out.println("Year published:");
                int publishedYear = Integer.parseInt(input.nextLine());

                Magazine newMagazine = new Magazine(
                        String.valueOf(nextId),
                        title,
                        issueNumber,
                        category,
                        publishedYear,
                        true);

                try {
                    Unirest.post("http://10.151.168.5:3125/magazines")
                            .header("Content-Type", "application/json")
                            .body(gson.toJson(newMagazine))
                            .asString();
                    System.out.println("Ny tidning tillagd! [" + newMagazine.title + "]");
                } catch (UnirestException e) {
                    System.out.println("Kunde inte lägga till ny tidning: " + newMagazine.title);
                }
            } else if (val == 5) {
                while (true) {

                    // "Ta bort" meny
                    System.out.println("""
                            -------Ta bort------
                            (1) Ta bort bok
                            (2) Ta bort tidning
                            (3) Tillbaks
                            """);
                    int tbval = Integer.parseInt(input.nextLine());
                    if (tbval == 1) { // Tar bort bok med angivet id
                        System.out.println("Ange bokens id: ");
                        String dbId = input.nextLine();
                        Unirest.delete("http://10.151.168.5:3125/books/" + dbId)
                                .asString();
                        System.out.println("Tog bort bok med id: " + dbId);
                    } else if (tbval == 2) { // Tar bort tidning med angivet id
                        System.out.println("Ange tidningens id: ");
                        String dtId = input.nextLine();
                        Unirest.delete("http://10.151.168.5:3125/magazines/" + dtId)
                                .asString();
                        System.out.println("Tog bort tidning med id: " + dtId);

                    } else if (tbval == 3) { // Går tillbaks till start meny
                        break;
                    } else { // Felmeddelande om användare inte anger en siffra 1-3
                        System.out.println("Var god ange en giltig sifra (1-3)");
                    }
                }
            } else if (val == 6) { // Avslutar programmet
                System.out.println("Programmet avslutat.");
                break;
            }
        }
    }
}
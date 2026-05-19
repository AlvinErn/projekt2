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
        String URL = "http://10.151.168.5:3125/"; // URL till servern

        Scanner input = new Scanner(System.in);

        ArrayList<Book> books = new ArrayList<>();

        Unirest.delete("http://10.151.168.5:3125/books/YLa3Ryo60f0")
        .asString();

        while (true) {
            System.out.println("""
                    ------Library------
                    (1) Hämta & visa böcker
                    (2) Hämta & visa tidningar
                    (3) Lägg till bok
                    (4) Lägg till tidning
                    (5) Avsluta
                    (6) Ta bort saker
                    """);
            int val = Integer.parseInt(input.nextLine());

            if (val > 5 || val < 1) {
                System.out.println("Var god ange en giltig sifra (1-5)");
                System.out.println("");
            } else if (val == 1) {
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
                    // Felmedelande om den inte lyckas hämta från servern
                    System.out.println("Misslyckades hämta böcker!");
                }
            } else if (val == 2) {
                System.out.println("Hämtar tidningar...");
                try {
                    // Hämtar magasin
                    HttpResponse<String> response = Unirest.get("http://10.151.168.5:3125/magazines").asString();
                    Type listType = new TypeToken<ArrayList<Magazine>>() {
                    }.getType();

                    ArrayList<Magazine> magazines = gson.fromJson(response.getBody(), listType);

                    // Visar magasin
                    for (Magazine magazine : magazines) {
                        System.out.println("(Id: " + magazine.id + ") - " + magazine.title + " - " + magazine.category +
                                " - Published: " + magazine.publishedYear + " - No." + magazine.issueNumber
                                + " - [Available: " +
                                magazine.isAvailable + "]");
                    }
                } catch (UnirestException e) {
                    // Felmedelande om den inte lyckas hämta från servern
                    System.out.println("Misslyckades hämta tidningar");
                }
            } else if (val == 3) {

                int nextId = 1;

                for (Book book : books) {
                    int currentId = Integer.parseInt(book.id);

                    if(currentId >= nextId) {
                        nextId = currentId +1;
                    }
                }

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
                System.out.println("");
            } else if (val == 5) {
                System.out.println("Programmet avslutat.");
                break;
            } else if (val == 6) {
                System.out.println("""
                        -------Ta bort------
                        (1) Ta bort bok
                        (2) Ta bort tidning
                        (3) Tillbaks
                        """);
                        int tbval = Integer.parseInt(input.nextLine());
                        if (tbval == 1) {
                            System.out.println("Ange bok title: ");
                            String tbbok = input.nextLine();
                        } else if (tbval == 2) {

                        } else if (tbval == 3) {

                        } else {

                        }
            }
        }
    }
}
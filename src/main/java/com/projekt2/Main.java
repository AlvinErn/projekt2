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

        while (true) {
            System.out.println("""
                    ------Library------
                    (1) Get & view books
                    (2) Get & view magazines
                    (3) Add book
                    (4) Add magazine
                    """);
            int val = Integer.parseInt(input.nextLine());

            if (val > 6 || val < 1) {
                System.out.println("Please try again (1-6)");
                System.out.println("");
            } else if (val == 1) {
                System.out.println("Loading books...");
                try {
                    // Hämtar böcker
                    HttpResponse<String> response = Unirest.get("http://10.151.168.5:3125/books").asString();
                    Type listType = new TypeToken<ArrayList<Book>>(){}.getType();

                    ArrayList<Book> books = gson.fromJson(response.getBody(), listType);

                    // Visar böcker
                    for (Book book : books) {
                        // Skriver ut info om böckerna
                    System.out.println("(Id: " + book.id + ") - " + book.title + " - " + book.author +
                     " - " + book.genre + " - (s." + book.pages + ")" + " [Available: " + book.isAvailable + "]");
                }
                } catch (UnirestException e) {
                    // Felmedelande om den inte lyckas hämta från servern
                    System.out.println("Failed to get books");
                }
            } else if (val == 2) {
                System.out.println("Loading magazines...");
                try {
                    // Hämtar magasin
                    HttpResponse<String> response = Unirest.get("http://10.151.168.5:3125/magazines").asString();
                    Type listType = new TypeToken<ArrayList<Magazine>>(){}.getType();

                    ArrayList<Magazine> magazines = gson.fromJson(response.getBody(), listType);

                    // Visar magasin
                    for (Magazine magazine : magazines) {
                        System.out.println("(Id: " + magazine.id + ") - " + magazine.title + " - " + magazine.category + 
                        " - Published: " + magazine.publishedYear + " - No." + magazine.issueNumber + " - [Available: " + magazine.isAvailable + "]");
                    }
                } catch (UnirestException e) {
                    // Felmedelande om den inte lyckas hämta från servern
                    System.out.println("Failed to get magazines");
                }
            }
        }
    }
}
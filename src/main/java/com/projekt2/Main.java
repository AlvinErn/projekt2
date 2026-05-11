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

public class Main {
    public static void main(String[] args) {
        System.out.println("Välkommen till ditt bok och magasin bibliotek!");
        System.out.println("(1) Hämta böcker");
        System.out.println("(2) Hämta magasin");
        System.out.println("(3) Visa böcker");
        System.out.println("(4) Visa magasin");
        System.out.println("(5) Lägg till bok");
        System.out.println("(6) Lägg till magasin");
        
    }
}
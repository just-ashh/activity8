package com.angelclaire;

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.angelclaire.model.Grade;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws IOException {
        
        for(;;){
            System.out.println("""
                    === MENU ===
                    [1] Add Grades
                    [2] Display Grades
                    [0] Exit Program
                    """);
                    int userInput = sc.nextInt();
                    sc.nextLine();

        }

    public static void serializeGradesObject() throws IOException{
        Gson gson = new GsonBuilder().setPrettyPrinting().serializeNulls().create();
        FileWriter fr = new FileWriter("main/data/grades.json");
        gson.toJson(grades, fr);
        fr.close();
    }

    //method load json file and deserialize
    public static void deserializeGradesObject() throws IOException{
        


    }



    //method serializing single java object set to JSON then save it to grades.json


    //method loading JSON object from file and convert to java object

    }
}
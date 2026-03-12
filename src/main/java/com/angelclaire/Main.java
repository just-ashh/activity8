package com.angelclaire;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.lang.reflect.Type;
import com.google.gson.reflect.TypeToken;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.angelclaire.model.Grade;

public class Main {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws IOException {

        for (;;) {
            System.out.println("""
                    === MENU ===
                    [1] Add Grades
                    [2] Display Grades
                    [0] Exit Program
                    """);

            try {
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        addGrades();
                        break;
                    case 2:
                        displayGrades();
                        break;
                    case 0:
                        System.out.println("Exiting program...");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                e.printStackTrace();
                sc.nextLine();
            }
        }
    }

    public static void addGrades() throws IOException {
        try {
            System.out.println();
            System.out.println("""
                    [1] Animation Design
                    [2] Motion Graphics
                    [3] Web Development
                    [0] Back to Main Menu
                    """);
            int userInput = sc.nextInt();
            sc.nextLine();

            String subject;

            switch (userInput) {
                case 1:
                    subject = "Animation Design";
                    break;
                case 2:
                    subject = "Motion Graphics";
                    break;
                case 3:
                    subject = "Web Development";
                    break;
                case 0:
                    System.out.println("Returned to Main Menu...");
                    return;
                default:
                    System.out.println("Invalid subject.");
                    return;
            }
            System.out.println();
            System.out.println("Prelims: ");
            float prelims = (float) sc.nextDouble();
            System.out.println("Midterm: ");
            float midterm = (float) sc.nextDouble();
            System.out.println("Finals: ");
            float finals = (float) sc.nextDouble();

            Grade gradeUpdated = new Grade(subject, prelims, midterm, finals);

            saveGrades(gradeUpdated);

        } catch (Exception e) {
            e.printStackTrace();
            sc.nextLine();
        }
    }

    public static void saveGrades(Grade gradeUpdated) throws Exception {
        Gson gson = new GsonBuilder().setPrettyPrinting().serializeNulls().create();
        List<Grade> grades = new ArrayList<>();
        try {
            FileReader fr = new FileReader("activity8/src/main/data/grades.json");
            Type type = new TypeToken<ArrayList<Grade>>() {
            }.getType();
            grades = gson.fromJson(fr, type);
            fr.close();

            if (grades == null) {
                grades = new ArrayList<>();
            }
        } catch (Exception e) {
            grades = new ArrayList<>();
        }

        boolean updated = false;

        for (Grade g : grades) {
            if (g.getSubject().equalsIgnoreCase(gradeUpdated.getSubject())) {

                g.setPrelims(gradeUpdated.getPrelims());
                g.setMidterm(gradeUpdated.getMidterm());
                g.setFinals(gradeUpdated.getFinals());

                updated = true;
                break;
            }
        }
        if (!updated) {
            grades.add(gradeUpdated);
        }
        FileWriter fw = new FileWriter("activity8/src/main/data/grades.json");
        gson.toJson(grades, fw);
        fw.close();
    }

    public static void displayGrades() throws Exception {

        Gson gson = new Gson();

        FileReader fr = new FileReader("activity8/src/main/data/grades.json");

        Type gradesListType = new TypeToken<ArrayList<Grade>>() {
        }.getType();

        List<Grade> grades = gson.fromJson(fr, gradesListType);

        fr.close();

        grades.forEach((grade) -> {
            System.out.println(grade);
        });

    }
}

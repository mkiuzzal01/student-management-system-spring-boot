package com.example.student_management.util;

import com.example.student_management.model.Student;

import java.io.*;
import java.util.ArrayList;

public class FileUtil {

    private static final String FILE_NAME = "students.dat";

    // SAVE (Serialization)
    public static void save(ArrayList<Student> students) {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(
                             new FileOutputStream(FILE_NAME))) {

            out.writeObject(students);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

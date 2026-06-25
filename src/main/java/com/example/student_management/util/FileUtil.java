package com.example.student_management.util;

import com.example.student_management.model.Student;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class FileUtil {

    private static final Logger LOGGER = Logger.getLogger(FileUtil.class.getName());
    private static final String FILE_NAME = "students.dat";

    public static boolean save(ArrayList<Student> students) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(students);
            return true;
        } catch (IOException e) {
            LOGGER.log(Level.WARNING, "Failed to save students.dat", e);
            return false;
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Student> load() {
        Path path = Path.of(FILE_NAME);
        if (!Files.exists(path)) {
            return new ArrayList<>();
        }
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(path))) {
            return (ArrayList<Student>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            LOGGER.log(Level.WARNING, "Failed to load students.dat", e);
            return new ArrayList<>();
        }
    }
}

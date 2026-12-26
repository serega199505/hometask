package ru.aston.hometask.task2;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class DataReader {

    public static List<Student> readStudents(String fileName) throws IOException {
        InputStream in = DataReader.class
                .getClassLoader()
                .getResourceAsStream(fileName);

        if (in == null) {
            throw new IOException("Ресурс не найден в classpath: " + fileName);
        }

        try (Reader reader = new InputStreamReader(in, StandardCharsets.UTF_8)) {
            return new Gson().fromJson(
                    reader,
                    new TypeToken<List<Student>>() {
                    }.getType()
            );
        }
    }
}

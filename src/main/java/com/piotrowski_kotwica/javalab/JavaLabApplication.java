package com.piotrowski_kotwica.javalab;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;

@SpringBootApplication
public class JavaLabApplication {

    private static final String pathToClientListFile = "data\\clients.data";
    private static final String pathToHistoryFile = "data\\history.data";
    private static final String pathToCreditsFile = "data\\credits.data";
    private static final String pathToCoursesFile = "data\\courses.data";
    public static ArrayList<Person> clients = new ArrayList<>();
    public static ArrayList<OperationsHistory> operationsHistory = new ArrayList<>();
    public static ArrayList<CreditsHistory> creditsHistory = new ArrayList<>();
    public static WalutaConverter walutaConverter = new WalutaConverter();

    public static boolean serializeObjectToFile(Serializable object, String pathToFile) {
        if (object != null) {
            try {
                FileOutputStream fos = new FileOutputStream(pathToFile);
                final ByteArrayOutputStream byteArrayOS = new ByteArrayOutputStream();
                ObjectOutputStream oos = new ObjectOutputStream(byteArrayOS);

                oos.writeObject(object);

                fos.write(Base64.getEncoder().encodeToString(byteArrayOS.toByteArray()).getBytes(StandardCharsets.UTF_8));

                oos.close();
                fos.close();
                return true;
            }
            catch (IOException ioe) {
                ioe.printStackTrace();
                return false;
            }
        }

        return false;
    }

    public static Object deserializeObjectFromFile(String pathToFile) {
        try {
            FileInputStream fis = new FileInputStream(pathToFile);
            ByteArrayInputStream byteArrayIS = new ByteArrayInputStream(fis.readAllBytes());
            String text = new String(byteArrayIS.readAllBytes(), StandardCharsets.UTF_8);

            byte[] data = Base64.getDecoder().decode(text);

            ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(data));
            Object object = ois.readObject();

            ois.close();
            byteArrayIS.close();
            fis.close();

            return object;
        }
        catch (EOFException eof) {
            System.out.printf("Plik: \"%s\" jest pusty.\r\n", pathToFile);
            return null;
        }
        catch (FileNotFoundException fnf) {
            System.out.printf("Plik: \"%s\" nie istnieje.\n", pathToFile);
            return null;
        }
        catch (IOException ioe) {
            ioe.printStackTrace();
            return null;
        }
        catch (ClassNotFoundException c) {
            System.out.println("Class not found");
            c.printStackTrace();
            return null;
        }
    }

    public static void serializeClientsFile() {
        if (!serializeObjectToFile(clients, pathToClientListFile)) {
            System.err.println("Błąd podczas serializacji danych klientów.");
        }
    }

    public static void serializeOperationsHistoryFile() {
        if (!serializeObjectToFile(operationsHistory, pathToHistoryFile)) {
            System.err.println("Błąd podczas serializacji historii operacji.");
        }
    }

    public static void serializeCreditsFile() {
        if (!serializeObjectToFile(creditsHistory, pathToCreditsFile)) {
            System.err.println("Błąd podczas serializacji danych o kredytach.");
        }
    }

    public static void serializeCoursesFile() {
        if (!serializeObjectToFile(walutaConverter, pathToCoursesFile)) {
            System.err.println("Błąd podczas serializacji danych o kursach walut.");
        }
    }

    public static void main(String[] args) {
        SpringApplication.run(JavaLabApplication.class, args);

        Object readedObject = deserializeObjectFromFile(pathToClientListFile);
        if (readedObject != null) {
            clients = (ArrayList<Person>) readedObject;
        }

        readedObject = deserializeObjectFromFile(pathToHistoryFile);
        if (readedObject != null) {
            operationsHistory = (ArrayList<OperationsHistory>) readedObject;
        }

        readedObject = deserializeObjectFromFile(pathToCreditsFile);
        if (readedObject != null) {
            creditsHistory = (ArrayList<CreditsHistory>) readedObject;
        }

        readedObject = deserializeObjectFromFile(pathToCoursesFile);
        if (readedObject != null) {
            walutaConverter = (WalutaConverter) readedObject;
        }
    }
}
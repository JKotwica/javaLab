package com.piotrowski_kotwica.javalab;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.*;
import java.util.ArrayList;

@SpringBootApplication
public class JavaLabApplication {

    private static final String pathToListFile = "data\\clients.data";
    public static ArrayList<Person> clients = new ArrayList<>();
    public static WalutaConverter walutaConverter = new WalutaConverter();

    public static boolean serializeClientsFile() {
        try {
            FileOutputStream fos = new FileOutputStream(pathToListFile);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(clients);
            oos.close();
            fos.close();
        }
        catch (IOException ioe) {
            ioe.printStackTrace();
        }

        return true;
    }

    public static boolean deserializeClientsFile() {
        try {
            FileInputStream fis = new FileInputStream(pathToListFile);
            ObjectInputStream ois = new ObjectInputStream(fis);

            clients = (ArrayList) ois.readObject();

            ois.close();
            fis.close();
        }
        catch (EOFException eof) {
            System.out.println("Plik z danymi klientów jest pusty");
            return false;
        }
        catch (IOException ioe) {
            ioe.printStackTrace();
            return false;
        }
        catch (ClassNotFoundException c) {
            System.out.println("Class not found");
            c.printStackTrace();
            return false;
        }

        return true;
    }

    public static void main(String[] args) {
        SpringApplication.run(JavaLabApplication.class, args);
        deserializeClientsFile();
    }
}
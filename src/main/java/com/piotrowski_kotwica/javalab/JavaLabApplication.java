package com.piotrowski_kotwica.javalab;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.*;
import java.util.ArrayList;

@SpringBootApplication
public class JavaLabApplication {

    private static final String pathToListFile = "data\\clients.data";
    private static final String pathToHistoryFile = "data\\history.data";
    private static final String pathToCreditsFile = "data\\credits.data";
    public static ArrayList<Person> clients = new ArrayList<>();
    public static ArrayList<OperationsHistory> operationsHistory = new ArrayList<>();
    public static ArrayList<CreditsHistory> creditsHistory = new ArrayList<>();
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
        catch (FileNotFoundException fnf) {
            System.out.println("Plik z danymi klientów nie istnieje. Zostanie utworzony");

            try {
                File file = new File(pathToListFile);
                file.createNewFile();
            }
            catch (IOException ioe) {
                ioe.printStackTrace();
                return false;
            }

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

    public static boolean serializeOperationsHistoryFile() {
        try {
            FileOutputStream fos = new FileOutputStream(pathToHistoryFile);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(operationsHistory);
            oos.close();
            fos.close();
        }
        catch (IOException ioe) {
            ioe.printStackTrace();
        }

        return true;
    }

    public static boolean deserializeOperationsHistoryFile() {
        try {
            FileInputStream fis = new FileInputStream(pathToHistoryFile);
            ObjectInputStream ois = new ObjectInputStream(fis);

            operationsHistory = (ArrayList) ois.readObject();

            ois.close();
            fis.close();
        }
        catch (EOFException eof) {
            System.out.println("Plik z historią klienta operacji jest pusty");
            return false;
        }
        catch (FileNotFoundException fnf) {
            System.out.println("Plik z historią operacji nie istnieje. Zostanie utworzony");

            try {
                File file = new File(pathToHistoryFile);
                file.createNewFile();
            }
            catch (IOException ioe) {
                ioe.printStackTrace();
                return false;
            }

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

    public static boolean serializeCreditsFile() {
        try {
            FileOutputStream fos = new FileOutputStream(pathToCreditsFile);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(creditsHistory);
            oos.close();
            fos.close();
        }
        catch (IOException ioe) {
            ioe.printStackTrace();
        }

        return true;
    }

    public static boolean deserializeCreditsFile() {
        try {
            FileInputStream fis = new FileInputStream(pathToCreditsFile);
            ObjectInputStream ois = new ObjectInputStream(fis);

            creditsHistory = (ArrayList) ois.readObject();

            ois.close();
            fis.close();
        }
        catch (EOFException eof) {
            System.out.println("Plik z ratami kredytów jest pusty");
            return false;
        }
        catch (FileNotFoundException fnf) {
            System.out.println("Plik z ratami kredytów nie istnieje. Zostanie utworzony");

            try {
                File file = new File(pathToCreditsFile);
                file.createNewFile();
            }
            catch (IOException ioe) {
                ioe.printStackTrace();
                return false;
            }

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
        deserializeOperationsHistoryFile();
        deserializeCreditsFile();
    }
}
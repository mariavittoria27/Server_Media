package org.example;

import java.net.*;
import java.io.*;
import java.util.*;

/*
 * La classe ServerMedia
 * rappresenta il server TCP che:
 * accetta la connessione del client
 * verifica le credenziali
 * riceve una lista di numeri
 * calcola la media aritmetica
 * invia il risultato al client
 */
public class ServerMedia {

    //Struttura dati che contiene gli utenti autorizzati
    private static Map<String, String> utenti = new HashMap<>();

    public static void main(String[] args) {

        //Inserimento utenti "già presenti nel server"
        utenti.put("admin", "1234");
        utenti.put("studente", "abcd");

        try {
            //Creazione del ServerSocket sulla porta 5000
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Server avviato, in attesa di connessioni...");

            //Il server resta in attesa finché un client si connette
            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connesso");

            //Stream per ricevere dati dal client
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream()));

            //Stream per inviare dati al client
            PrintWriter out = new PrintWriter(
                    clientSocket.getOutputStream(), true);

            //FASE DI LOGIN

            // Ricezione username e password dal client
            String username = in.readLine();
            String password = in.readLine();

            //Controllo delle credenziali
            if (!autentica(username, password)) {
                // Se il login fallisce, il server avvisa il client e chiude
                out.println("LOGIN FALLITO");
                clientSocket.close();
                serverSocket.close();
                return;
            }

            //Se il login è corretto
            out.println("LOGIN AVVENUTO CON SUCCESSO");

            //FUNZIONALITÀ PRINCIPALE

            //Ricezione della stringa di numeri (es. "4 6 10")
            String numeri = in.readLine();

            //Calcolo della media aritmetica
            double media = calcolaMedia(numeri);

            //Invio del risultato al client
            out.println("Media = " + media);

            //Chiusura connessioni
            clientSocket.close();
            serverSocket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /*
     * Metodo che verifica se username e password
     * corrispondono a un utente registrato
     */
    private static boolean autentica(String user, String pass) {
        return utenti.containsKey(user) && utenti.get(user).equals(pass);
    }

    /*
     * Metodo che calcola la media aritmetica
     * partendo da una stringa di numeri separati da spazio
     */
    private static double calcolaMedia(String input) {
        String[] parti = input.split(" "); //separa i numeri
        double somma = 0;

        for (String s : parti) {
            somma += Double.parseDouble(s); //converte e somma
        }

        return somma / parti.length; //formula della media
    }
}

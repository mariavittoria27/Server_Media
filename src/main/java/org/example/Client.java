import java.net.*;
import java.io.*;
import java.util.*;

/*
 * La classe Client
 * rappresenta il client che:
 * si connette al server TCP
 * invia le credenziali
 * invia una lista di numeri
 * riceve e stampa la media calcolata dal server
 */

/*
 * ----ISTRUZIONI per l'uso:----
 * avvia il server: tasto dx e "Run MediaServer.main()"
 * avvia il client: tasto dx e "Run Client.main()"
 * inserisci username: "admin"
 * e password: "1234"
 * se inserisci altre credenziali il login fallirà
 */

public class Client {

    public static void main(String[] args) {
        try {
            //Connessione al server sulla macchina locale e porta 5000
            Socket socket = new Socket("localhost", 5000);

            //Stream per ricevere dati dal server
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            //Stream per inviare dati al server
            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            //Scanner per leggere input da tastiera
            Scanner scanner = new Scanner(System.in);

            //FASE DI LOGIN

            System.out.print("Username: ");
            out.println(scanner.nextLine()); //invio username

            System.out.print("Password: ");
            out.println(scanner.nextLine()); //invio password

            //Lettura risposta del server
            String risposta = in.readLine();
            System.out.println("Server: " + risposta);

            //Se il login fallisce, il client termina
            if (!risposta.equals("LOGIN AVVENUTO CON SUCCESSO")) {
                socket.close();
                return;
            }

            //INVIO DEI NUMERI

            System.out.print("Inserisci numeri separati da spazio: ");
            out.println(scanner.nextLine()); // invio numeri al server

            //RICEZIONE RISULTATO

            String risultato = in.readLine(); // ricezione media
            System.out.println("Server: " + risultato);

            //Chiusura connessione
            socket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
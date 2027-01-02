package com.javatzides;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;
import com.google.gson.Gson;

//--ΚΛΑΣΗ ΔΙΕΠΑΦΩΝ
/*
 Στέλνει στο κεντρικό σύστημα ελέγχου και λαμβάνει
 πληροφορίες για το πλήθος τω ορόφων και των ανελκυστήρων (GET)
*/
public class ConfigCentral {

    private int floors;
    private int elevators;

    public boolean getConfig() {

        //Δημιουργία αντικειμένου για επικοινωνία
        HttpClient cl = HttpClient.newHttpClient();
        //Δημιουργία HTTP αιτήματος
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(
                    "api/v1/central/config"))   //Problem!!!
            .GET()
            .build();
        try {
            //Αποστολή αιτήμαατος
            HttpResponse<String> res = cl.send(
                req,
                HttpResponse.BodyHandlers.ofString()
            );
            if (res.statusCode() == 200) {
                Gson gson = new Gson();
                ConfigCentral co = gson.fromJson(res.body(), ConfigCentral.class);
                this.floors = co.floors;
                this.elevators = co.elevators;
                return true;
            } else {
                System.out.println("Status code:" + res.statusCode());
                return false;
            }
        } catch (IOException e) {
            System.out.println("Πρόβλημα επικοινωνίας");
            System.out.println(e.getMessage());
            return false;
        } catch (InterruptedException ex) {
            System.out.println("Το αίτημα διακόπηκε");
            System.out.println(ex.getMessage());
            Thread.currentThread().interrupt();
            return false;
        }
    }
    public int getFloors() {
        return floors;
    }
    public int getElevators() { 
        return elevators;
    }
}

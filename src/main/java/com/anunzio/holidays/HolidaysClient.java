// Developed for Anunzio International by Anzul Aqeel. Contact +971545822608 or +971585515742. Linkedin Profile: linkedin.com/in/anzulaqeel

/*
 * Developed for Anunzio International by Anzul Aqeel
 * Contact +971545822608 or +971585515742
 */

package com.anunzio.holidays;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;

public class HolidaysClient {

    private static final String BASE_URL = "https://date.nager.at/api/v3";
    private final HttpClient httpClient;

    public HolidaysClient() {
        this.httpClient = HttpClient.newHttpClient();
    }

    private String sendRequest(String endpoint) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + endpoint))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

    public String getHolidays(int year, String countryCode) throws IOException, InterruptedException {
        return sendRequest("/PublicHolidays/" + year + "/" + countryCode);
    }

    public String getNextPublicHolidays(String countryCode) throws IOException, InterruptedException {
        return sendRequest("/NextPublicHolidays/" + countryCode);
    }

    public String getNextPublicHolidaysWorldwide() throws IOException, InterruptedException {
        return sendRequest("/NextPublicHolidaysWorldwide");
    }

    public String getLongWeekends(int year, String countryCode) throws IOException, InterruptedException {
        return sendRequest("/LongWeekend/" + year + "/" + countryCode);
    }
}

// Developed for Anunzio International by Anzul Aqeel. Contact +971545822608 or +971585515742. Linkedin Profile: linkedin.com/in/anzulaqeel

package de.flingelli.training;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.stream.Collectors;

public class GitHubConnector {
    private final String url;

    public GitHubConnector(String url) {
        this.url = url;
    }

    public String getUserInformation(String username) throws IOException {
        URL urlCall = new URL(url + "users/" + username);
        HttpURLConnection conn = (HttpURLConnection) urlCall.openConnection();

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        return reader.lines().collect(Collectors.joining());
    }

    public String putUserInformation(String username) throws IOException {
        URL urlCall = new URL(url + "users/" + username);
        HttpURLConnection conn = (HttpURLConnection) urlCall.openConnection();
        String method = "PUT";
        conn.setRequestMethod(method);

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        return reader.lines().collect(Collectors.joining());
    }

    public String postUserInformation(String username, String jsonPayload) throws IOException {
        URL urlCall = new URL(url + "users/" + username);
        HttpURLConnection conn = (HttpURLConnection) urlCall.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        try (java.io.OutputStream os = conn.getOutputStream()) {
            byte[] input = jsonPayload.getBytes("utf-8");
            os.write(input, 0, input.length);
        }

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        return reader.lines().collect(Collectors.joining());
    }

    public String getUserWithCustomHeader(String username, String apiToken) throws IOException {
        URL urlCall = new URL(url + "users/" + username);
        HttpURLConnection conn = (HttpURLConnection) urlCall.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("X-API-Token", apiToken);

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        return reader.lines().collect(Collectors.joining());
    }

    public int deleteUser(String username) throws IOException {
        URL urlCall = new URL(url + "users/" + username);
        HttpURLConnection conn = (HttpURLConnection) urlCall.openConnection();
        conn.setRequestMethod("DELETE");

        return conn.getResponseCode();
    }
}

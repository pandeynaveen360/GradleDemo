package org.example;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        System.out.println("Calling JSON API...");

        OkHttpClient client = new OkHttpClient();
        String url = "https://jsonplaceholder.typicode.com/todos/1";

        Request request = new Request.Builder()
                .url(url)
                .addHeader("Accept", "application/json")
                .build();

        try (Response response = client.newCall(request).execute()) {

            if (!response.isSuccessful()) {
                System.out.println("Request failed with code: " + response.code());
                return;
            }

            String responseBody = response.body().string();

            // Check if response looks like JSON
            if (responseBody.startsWith("{") || responseBody.startsWith("[")) {
                System.out.println("✅ Response is JSON");
            } else {
                System.out.println("❌ Response is NOT JSON");
            }

            System.out.println("JSON Response:");
            System.out.println(responseBody);

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}

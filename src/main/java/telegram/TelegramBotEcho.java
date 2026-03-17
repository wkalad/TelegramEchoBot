package telegram;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import dto.Result;
import dto.SendMessageResponse;
import dto.Update;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.util.List;


public class TelegramBotEcho {


    private final String API_BASE = "https://api.telegram.org/bot";
    private final String token;
    private final Gson gson;
    private final HttpClient client;

    public TelegramBotEcho(String token) {
        client = HttpClient.newHttpClient();
        this.token = token;
        gson = new Gson();
    }


    public List<Update> getUpdates(int offset) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_BASE+token+"/getUpdates?offset="+offset))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if(response.statusCode() != 200){
            throw new RuntimeException("getUpdates HTTP " + response.statusCode());
        }

        Result result = gson.fromJson(response.body(), Result.class);

        if (!result.ok()){
            throw new RuntimeException("getUpdates ErrorApi " + result);
        }

        return result.result();
    }

    public void sendMessage(String message, String chatId) throws IOException, InterruptedException {


        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_BASE+token+"/sendMessage"))
                .POST(BodyPublishers.ofString("{\"chat_id\":" + chatId + ", \"text\": \"" + message + "\"}"))
                .setHeader("Content-Type", "application/json")
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        if(response.statusCode() != 200){
            throw new RuntimeException("sendMessage HTTP " + response.statusCode());
        }

        SendMessageResponse sendMessageResponse = gson.fromJson(response.body(), SendMessageResponse.class);

        if (!sendMessageResponse.ok()){
            throw new RuntimeException("sendMessage ErrorApi " + sendMessageResponse);
        }

    }



}

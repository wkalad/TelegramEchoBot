package org.example;

import dto.Update;
import telegram.TelegramBotEcho;

import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {

        String token = "7535808063:AAFpLYeYJC9RTVRlNhlTWB2yVqOQYU-V7iM";

        TelegramBotEcho bot = new TelegramBotEcho(token);


        bot.getUpdates().forEach(n -> {
            try {
                processMessage(bot, n);
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });


    }

    private static String processMessage(TelegramBotEcho bot, Update n) throws IOException, InterruptedException {
        bot.sendMessage(n.message().text(), String.valueOf(n.message().chat().id()));

        return n.message().text();

    }
}
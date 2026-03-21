package org.example;

import dto.Update;
import telegram.TelegramBotEcho;

import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {

        String token = System.getenv("BOT_ECHO_KEY");

        TelegramBotEcho bot = new TelegramBotEcho(token);

        final int[] updateId = new int[1];
        updateId[0] = 0;

        bot.getUpdates(updateId[0]).forEach(n -> {
            try {
                updateId[0] = processMessage(bot, n);
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        boolean running = true;

        while(true){
            bot.getUpdates(updateId[0]+1).forEach(n -> {
                try {
                    updateId[0] = processMessage(bot, n);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
        }




    }

    private static int processMessage(TelegramBotEcho bot, Update n) throws IOException, InterruptedException {

        if(n.message().text() instanceof String){
            bot.sendMessage(n.message().text(), String.valueOf(n.message().chat().id()));
        }

        return n.update_id();

    }
}
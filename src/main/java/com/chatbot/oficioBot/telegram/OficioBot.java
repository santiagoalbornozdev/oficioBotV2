package com.chatbot.oficioBot.telegram;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;


public class OficioBot extends TelegramLongPollingBot {

    @Override
    public String getBotUsername() {
        return "OficiosSAV2_bot"; // nombre del bot en BotFather
    }

    @Override
    public String getBotToken() {
        return "7637620336:AAGyjrG51y8wS2aGM-_-lj6A3QoRMWxJi74"; // token real del bot
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String oficio = update.getMessage().getText().trim();
            String chatId = update.getMessage().getChatId().toString();

            String respuesta = consultarAPI(oficio);
            SendMessage mensaje = new SendMessage(chatId, respuesta);
            try {
                execute(mensaje);
            } catch (TelegramApiException e) {
                e.printStackTrace();
            }
        }
    }

    private String consultarAPI(String oficio) {
        try {
            URL url = new URL("http://localhost:8080/api/personas/oficio/" + oficio);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder json = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {
                json.append(line);
            }
            in.close();

            if (json.toString().contains("nombre")) {
                return "Personas con oficio '" + oficio + "':\n" + json.toString();
            } else {
                return "No se encontraron personas con ese oficio.";
            }

        } catch (Exception e) {
            return "Error al consultar el oficio.";
        }
    }
}
package com.perisic.heart.engine;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.Base64;
import javax.imageio.ImageIO;

public class GameServer {

    //Basic utility method to read string for URL.
    private static String readUrl(String urlString) {
        try {
            URL url = new URI(urlString).toURL();
            InputStream inputStream = url.openStream();
            // Choose anyone of
            // https://stackoverflow.com/questions/309424/how-do-i-read-convert-an-inputstream-into-a-string-in-java
            // to convert InputStream to String.
            ByteArrayOutputStream result = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) != -1) {
                result.write(buffer, 0, length);
            }
            return result.toString("UTF-8");
        } catch (Exception e) {
            System.out.println("An Error occured: " + e.toString());
            e.printStackTrace();
            return null;
        }
    }

    // Retrieves a random game from the web site.
    public Game getRandomGame() {
        String tomatoapi = "https://marcconrad.com/uob/heart/api.php?out=csv&base64=yes";
        String dataraw = readUrl(tomatoapi);
        String[] data = dataraw.split(",");
        byte[] decodeImg = Base64.getDecoder().decode(data[0]);
        ByteArrayInputStream quest = new ByteArrayInputStream(decodeImg);
        int solution = Integer.parseInt(data[1]);
        BufferedImage img = null;
        try {
            img = ImageIO.read(quest);
            return new Game(img, solution);
        } catch (IOException e1) {
            e1.printStackTrace();
            return null;
        }
    }

}
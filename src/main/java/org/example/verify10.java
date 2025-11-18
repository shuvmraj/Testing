package org.example;

import com.google.zxing.*;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class verify10 {
    public static void main(String[] args) {
        try {
            // ✅ QR code image URL
            String imageUrl = "https://api.qrserver.com/v1/create-qr-code/?data=CampusTraining2025&size=200x200";
            System.out.println("Fetching QR image from: " + imageUrl);

            // Read the image from the given URL
            InputStream inputStream = new URL(imageUrl).openStream();
            BufferedImage bufferedImage = ImageIO.read(inputStream);

            if (bufferedImage == null) {
                System.out.println("❌ Unable to load image from URL.");
                return;
            }

            // Convert image to a binary bitmap
            LuminanceSource source = new BufferedImageLuminanceSource(bufferedImage);
            BinaryBitmap bitmap = new BinaryBitmap(new HybridBinarizer(source));

            // Decode QR with ZXing
            Map<DecodeHintType, Object> hints = new HashMap<>();
            hints.put(DecodeHintType.CHARACTER_SET, "UTF-8");

            Result result = new MultiFormatReader().decode(bitmap, hints);

            System.out.println("✅ Decoded text: " + result.getText());

        } catch (NotFoundException e) {
            System.out.println("❌ No QR code found in the image.");
        } catch (Exception e) {
            System.out.println("⚠️ Error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
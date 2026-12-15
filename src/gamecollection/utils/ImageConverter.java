package gamecollection.utils;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageOutputStream;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

//This is a TwelveMonkeys ImageIO script for resizing images and making them into jpg
//it uses the .jar files from lib folder
public final class ImageConverter {
    private static final int MAX_SIZE = 400;
    private static final float JPEG_QUALITY = 0.85f;

    private ImageConverter() {
    }

    // Decode any supported picture, scale it down so its longest side is at most
    // MAX_SIZE (aspect ratio preserved, never upscaled), flatten transparency
    // onto white and write it as a JPEG with slight compression.
    public static void saveAsJpg(File source, Path target) throws IOException {
        BufferedImage original = ImageIO.read(source);
        if (original == null) {
            throw new IOException("Unsupported image format: " + source.getName());
        }

        int longestSide = Math.max(original.getWidth(), original.getHeight());
        double scale = Math.min(1.0, MAX_SIZE / (double) longestSide);
        int width = Math.max(1, (int) Math.round(original.getWidth() * scale));
        int height = Math.max(1, (int) Math.round(original.getHeight() * scale));

        // RGB canvas (no alpha), filled white so transparent images do not turn black
        BufferedImage resized = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = resized.createGraphics();
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, width, height);
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g.setRenderingHint(RenderingHints.KEY_RENDERING,
                RenderingHints.VALUE_RENDER_QUALITY);
        g.drawImage(original, 0, 0, width, height, null);
        g.dispose();

        ImageWriter writer = ImageIO.getImageWritersByFormatName("jpg").next();
        ImageWriteParam params = writer.getDefaultWriteParam();
        params.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
        params.setCompressionQuality(JPEG_QUALITY);

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (ImageOutputStream out = ImageIO.createImageOutputStream(buffer)) {
            writer.setOutput(out);
            writer.write(null, new IIOImage(resized, null, null), params);
        } finally {
            writer.dispose();
        }

        if (target.getParent() != null) {
            Files.createDirectories(target.getParent());
        }
        Files.write(target, buffer.toByteArray());
    }
}

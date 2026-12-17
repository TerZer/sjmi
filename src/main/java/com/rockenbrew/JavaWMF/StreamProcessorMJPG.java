package com.rockenbrew.JavaWMF;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;

public class StreamProcessorMJPG extends StreamProcessor {

    @Override
    public BufferedImage processImage(byte[] imageByteArray, int w, int h) {
        ByteArrayInputStream is = new ByteArrayInputStream(imageByteArray);
        try {
            return ImageIO.read(is);
        } catch (IOException e) {
            return null;
        }
    }
}

import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.util.Map;
import java.util.HashMap;
import java.io.InputStream;

public class ImageLoader {
    private final Map<String, BufferedImage> images = new HashMap<>();

    public BufferedImage getImage(String modelName) {
        if (images.containsKey(modelName)) {
            return images.get(modelName);
        }

        String path = "pics/" + modelName + ".jpg";

        try (InputStream stream = ImageLoader.class.getResourceAsStream(path)) {
            if (stream == null) {
                return null;
            }

            BufferedImage image = ImageIO.read(stream);
            images.put(modelName, image);
            return image;

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

}
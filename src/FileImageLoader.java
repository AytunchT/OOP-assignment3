import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;

// Loads the picture for a model from pics/<modelName>.jpg and keeps it for next time.
public class FileImageLoader implements CarImageSource {
    private final Map<String, BufferedImage> images = new HashMap<>();

    @Override
    public BufferedImage getImage(String modelName) {
        if (!images.containsKey(modelName)) {
            images.put(modelName, load(modelName));
        }
        return images.get(modelName);
    }

    private BufferedImage load(String modelName) {
        try (InputStream in = FileImageLoader.class.getResourceAsStream("pics/" + modelName + ".jpg")) {
            if (in == null) {
                return null;
            }
            return ImageIO.read(in);
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
    }
}

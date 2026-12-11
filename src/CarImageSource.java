import java.awt.image.BufferedImage;

public interface CarImageSource {
    BufferedImage getImage(String modelName);
}

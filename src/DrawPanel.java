import java.awt.*;
import java.awt.image.BufferedImage;
import javax.swing.*;

// This panel represents the animated part of the view with the car images.

public class DrawPanel extends JPanel implements SimulationListener {
    private final SimulationState state;
    private final CarImageSource images;

    public DrawPanel(int x, int y, SimulationState state, CarImageSource images) {
        this.state = state;
        this.images = images;
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.black);
    }

    // This method is called each time the panel updates/refreshes/repaints itself
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (CarState car : state.getCars()) {
            BufferedImage image = images.getImage(car.getModelName());
            int x = (int) Math.round(car.getX());
            int y = (int) Math.round(car.getY());
            g.drawImage(image, x, y, null);
        }
    }

    @Override
    public void modelChanged() {
        // repaint() calls the paintComponent method of the panel
        repaint();
    }
}

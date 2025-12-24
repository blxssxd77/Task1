import java.awt.*;

public class Sun implements DrawObject{
    private Color color;

    public Sun(final Color color) {
        this.color = color;
    }

    @Override
    public void paint(Graphics gr, int currentWidth, int currentHeight) {
        Graphics2D g = (Graphics2D) gr;
        int diameter = (int)(0.2 * Math.min(currentWidth, currentHeight));
        int x = (int)(0.8 * currentWidth);
        int y = (int)(0.1 * currentHeight);
        g.setColor(this.color);
        g.fillOval(x, y, diameter, diameter);
    }
}

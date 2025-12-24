import java.awt.*;

public class Background implements DrawObject{
    private Color color;

    public Background(final Color color) {
        this.color = color;
    }

    @Override
    public void paint(Graphics gr, int currentWidth, int currentHeight) {
        Graphics2D g = (Graphics2D) gr;
        int y = 2*currentHeight/3;
        int x = 0;
        int width = currentWidth;
        int height = currentHeight/3;

        g.setColor(this.color);
        g.fillRect(x, y, width, height);
    }
}

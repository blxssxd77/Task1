import java.awt.*;

public class Land implements DrawObject {
    private Color color;

    public Land(final Color color) {
        this.color = color;
    }

    @Override
    public void paint(Graphics gr, int currentWidth, int currentHeight) {
        Graphics2D g = (Graphics2D) gr;
        int x = 0;
        int width = currentWidth;
        int height = (int)(0.1 * currentHeight);
        int y = currentHeight - (currentHeight / 3) - height;

        g.setColor(this.color);
        g.fillRect(x,y,width,height);
    }
}

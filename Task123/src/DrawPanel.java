import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class DrawPanel extends JPanel{


    private List<DrawObject> parts;

    public DrawPanel(final List<DrawObject> parts) {
        this.parts = parts;
        this.setBackground(new Color(87, 222, 236));
    }

    @Override
    public void paint(final Graphics gr) {
        super.paint(gr);
        Graphics2D g = (Graphics2D) gr;
        int currentWidth = this.getWidth();
        int currentHeight = this.getHeight();
        for (DrawObject part : parts) {
            part.paint(g, currentWidth, currentHeight);
        }
    }

}
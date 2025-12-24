import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Clouds implements DrawObject, ActionListener {
    private final Color color;
    private final Timer timer;
    private int ticksFromStart = 0;
    private final JPanel panel;

    public Clouds(Color color, int timerDelay, JPanel panel) {
        this.color = color;
        this.panel = panel;
        //таймер
        this.timer = new Timer(timerDelay, this);
        this.timer.start();
    }

    @Override
    public void paint(Graphics gr, int currentWidth, int currentHeight) {
        Graphics2D g = (Graphics2D) gr;

        java.awt.geom.AffineTransform old = g.getTransform();
        g.translate(ticksFromStart, 0);

        int groundHeight = (int)(0.1 * currentHeight);
        int baseY = currentHeight - (currentHeight / 2) - groundHeight;

        //облако2
        int cloud1X = (int)(0.1 * currentWidth);
        int cloud1Y = baseY - (int)(0.05 * currentHeight);
        drawSmallCloud(g, cloud1X, cloud1Y, (int)(0.12 * currentWidth), (int)(0.06 * currentHeight));

        //облако2
        int cloud2X = cloud1X + (int)(0.25 * currentWidth);
        int cloud2Y = baseY - (int)(0.15 * currentHeight);
        drawLargeCloud(g, cloud2X, cloud2Y, (int)(0.22 * currentWidth), (int)(0.1 * currentHeight));

        //облако3
        int cloud3X = cloud1X + (int)(0.5 * currentWidth);
        int cloud3Y = baseY - (int)(0.08 * currentHeight);
        drawMediumCloud(g, cloud3X, cloud3Y, (int)(0.18 * currentWidth), (int)(0.08 * currentHeight));

        //облако4
        int cloud4X = cloud1X + (int)(0.75 * currentWidth);
        int cloud4Y = baseY - (int)(0.12 * currentHeight);
        drawLongCloud(g, cloud4X, cloud4Y, (int)(0.25 * currentWidth), (int)(0.07 * currentHeight));
        g.setTransform(old);
    }

    //облако1
    private void drawSmallCloud(Graphics2D g, int x, int y, int width, int height) {
        g.setColor(color);
        int circle1 = height;
        int circle2 = (int)(height * 0.8);
        int circle3 = (int)(height * 0.6);

        g.fillOval(x, y, circle1, circle1);
        g.fillOval(x + circle1/2, y - circle2/4, circle2, circle2);
        g.fillOval(x + circle1, y, circle3, circle3);
    }

    //облако2
    private void drawLargeCloud(Graphics2D g, int x, int y, int width, int height) {
        g.setColor(color);
        int big = height;
        int medium = (int)(height * 0.8);
        int small = (int)(height * 0.6);

        g.fillOval(x, y, big, big);
        g.fillOval(x + big/2, y - medium/3, medium, medium);
        g.fillOval(x + big, y, medium, medium);
        g.fillOval(x + big/4, y - small/2, small, small);
        g.fillOval(x + big*3/4, y - small/3, small, small);
        g.fillOval(x + big/2, y + big/4, small, small);
    }

    //облако3
    private void drawMediumCloud(Graphics2D g, int x, int y, int width, int height) {
        g.setColor(color);
        int circle1 = height;
        int circle2 = (int)(height * 0.9);
        int circle3 = (int)(height * 0.7);
        int circle4 = (int)(height * 0.5);

        g.fillOval(x, y, circle1, circle1);
        g.fillOval(x + circle1/2, y - circle2/3, circle2, circle2);
        g.fillOval(x + circle1, y, circle3, circle3);
        g.fillOval(x + circle1/3, y + circle1/4, circle4, circle4);
    }

    //облако4
    private void drawLongCloud(Graphics2D g, int x, int y, int width, int height) {
        g.setColor(color);
        int circle1 = height;
        int circle2 = (int)(height * 0.9);
        int circle3 = (int)(height * 0.8);
        int circle4 = (int)(height * 0.7);
        int circle5 = (int)(height * 0.6);

        g.fillOval(x, y, circle1, circle1);
        g.fillOval(x + circle1/2, y - circle2/4, circle2, circle2);
        g.fillOval(x + circle1, y, circle3, circle3);
        g.fillOval(x + circle1*3/2, y - circle4/3, circle4, circle4);
        g.fillOval(x + circle1*2, y, circle5, circle5);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() != timer) return;
        ticksFromStart += 1;
        panel.repaint();
    }
}
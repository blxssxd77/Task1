import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MainWindow extends JFrame {
    private DrawPanel panel = null;
    private List<DrawObject> parts;

    public MainWindow() throws HeadlessException {
        Color grassColor = new Color(32, 222, 26);
        Color sunColor = new Color(225, 221, 83);
        Color skyscrapersColor = new Color(245, 241, 241);
        Color trunkColor = new Color(139, 69, 19);
        Color leavesColor = new Color(34, 139, 34);
        Color hollowColor = new Color(101, 67, 33);

        parts = new ArrayList<>();
        panel = new DrawPanel(parts);
        this.add(panel);

        //добавление
        parts.add(new Background(grassColor));
        parts.add(new Sun(sunColor));
        parts.add(new Clouds(skyscrapersColor, 80, panel));
        parts.add(new Tree(trunkColor, leavesColor, hollowColor));
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}
import java.awt.*;

public class Tree implements DrawObject {
    private final Color trunkColor;
    private final Color leavesColor;
    private final Color hollowColor;

    public Tree(Color trunkColor, Color leavesColor, Color hollowColor) {
        this.trunkColor = trunkColor;
        this.leavesColor = leavesColor;
        this.hollowColor = hollowColor;
    }

    @Override
    public void paint(Graphics gr, int currentWidth, int currentHeight) {
        Graphics2D g = (Graphics2D) gr;
        int centerX = currentWidth / 2;

        //размеры дерева
        int trunkWidth = (int)(0.05 * currentWidth);
        int trunkHeight = (int)(0.2 * currentHeight);
        int mainLeavesDiameter = (int)(0.25 * currentWidth);

        //координаты ствола
        int trunkX = centerX - trunkWidth / 2;
        int trunkY = currentHeight - trunkHeight - (int)(0.1 * currentHeight);

        //ствол
        g.setColor(trunkColor);
        g.fillRect(trunkX, trunkY, trunkWidth, trunkHeight);

        //дупло
        int hollowDiameter = (int)(0.03 * currentWidth);
        int hollowX = centerX - hollowDiameter / 2;
        int hollowY = trunkY + trunkHeight / 3;
        g.setColor(hollowColor);
        g.fillOval(hollowX, hollowY, hollowDiameter, hollowDiameter);
        drawComplexLeaves(g, centerX, trunkY, mainLeavesDiameter);
    }

    private void drawComplexLeaves(Graphics2D g, int centerX, int trunkTopY, int mainDiameter) {
        g.setColor(leavesColor);

        //мейн круг
        int mainX = centerX - mainDiameter / 2;
        int mainY = trunkTopY - mainDiameter + (int)(0.05 * mainDiameter);
        g.fillOval(mainX, mainY, mainDiameter, mainDiameter);

        //доп круги1
        int smallDiameter1 = (int)(mainDiameter * 0.7);
        int smallDiameter2 = (int)(mainDiameter * 0.6);
        int smallDiameter3 = (int)(mainDiameter * 0.5);
        int bottomDiameter = (int)(mainDiameter * 0.55);

        //доп круги2
        g.fillOval(mainX - smallDiameter1/3, mainY - smallDiameter1/4, smallDiameter1, smallDiameter1);

        g.fillOval(mainX + mainDiameter - smallDiameter1*2/3, mainY - smallDiameter1/4, smallDiameter1, smallDiameter1);
        g.fillOval(mainX - smallDiameter2/2, mainY + smallDiameter2/4, smallDiameter2, smallDiameter2);

        g.fillOval(mainX + mainDiameter - smallDiameter2/2, mainY + smallDiameter2/4, smallDiameter2, smallDiameter2);
        g.fillOval(centerX - smallDiameter3/2, mainY - smallDiameter3/2, smallDiameter3, smallDiameter3);

        g.fillOval(mainX - bottomDiameter/4, mainY + mainDiameter/2, bottomDiameter, bottomDiameter);
        g.fillOval(mainX + mainDiameter - bottomDiameter*3/4, mainY + mainDiameter/2, bottomDiameter, bottomDiameter);
    }
}
package pro1.drawingModel;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;

public class Cross {
    private static final int SMALL_SIZE = 12;
    private static final int LARGE_SIZE = 24;

    private final Point center;
    private final Color color;

    public Cross(Point center, Color color) {
        this.center = center;
        this.color = color;
    }

    public void draw(Graphics2D graphics, boolean large) {
        int armSize = large ? LARGE_SIZE : SMALL_SIZE;
        graphics.setColor(this.color);
        graphics.setStroke(new BasicStroke(3, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        graphics.drawLine(this.center.x - armSize, this.center.y, this.center.x + armSize, this.center.y);
        graphics.drawLine(this.center.x, this.center.y - armSize, this.center.x, this.center.y + armSize);
    }
}

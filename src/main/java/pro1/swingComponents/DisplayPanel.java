package pro1.swingComponents;

import pro1.drawingModel.Cross;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.List;

public class DisplayPanel extends JPanel {
    private final List<Cross> crosses;
    private boolean largeCrosses;

    public DisplayPanel(List<Cross> crosses) {
        this.crosses = crosses;
        this.setBackground(Color.WHITE);
    }

    public void setLargeCrosses(boolean largeCrosses) {
        this.largeCrosses = largeCrosses;
        this.repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D graphics = (Graphics2D) g.create();
        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        for (Cross cross : this.crosses) {
            cross.draw(graphics, this.largeCrosses);
        }
        graphics.dispose();
    }
}

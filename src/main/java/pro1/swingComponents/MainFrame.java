package pro1.swingComponents;

import pro1.drawingModel.Cross;

import javax.swing.JFrame;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class MainFrame extends JFrame {
    private static final int MAX_CROSSES = 10;

    private final List<Cross> crosses = new ArrayList<>();
    private final DisplayPanel displayPanel;
    private Color selectedColor = Color.BLACK;

    public MainFrame() {
        this.setTitle("Drawing");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        this.displayPanel = new DisplayPanel(this.crosses);
        this.displayPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                addCross(e.getPoint());
            }
        });

        this.add(new OptionsPanel(this), BorderLayout.WEST);
        this.add(this.displayPanel, BorderLayout.CENTER);

        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setVisible(true);
    }

    public void setSelectedColor(Color selectedColor) {
        this.selectedColor = selectedColor;
    }

    public void setLargeCrosses(boolean largeCrosses) {
        this.displayPanel.setLargeCrosses(largeCrosses);
    }

    public void resetCrosses() {
        this.crosses.clear();
        this.displayPanel.repaint();
    }

    private void addCross(Point point) {
        this.crosses.add(new Cross(point, this.selectedColor));
        while (this.crosses.size() > MAX_CROSSES) {
            this.crosses.removeFirst();
        }
        this.displayPanel.repaint();
    }
}

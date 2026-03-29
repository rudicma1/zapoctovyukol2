package pro1.swingComponents;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Dimension;

public class OptionsPanel extends JPanel {
    private final MainFrame parent;
    private final JPanel colorPreview = new JPanel();
    private final JSlider redSlider = createSlider();
    private final JSlider greenSlider = createSlider();
    private final JSlider blueSlider = createSlider();

    public OptionsPanel(MainFrame parent) {
        this.parent = parent;

        this.setPreferredSize(new Dimension(240, 0));
        this.setMinimumSize(new Dimension(150, 0));
        this.setMaximumSize(new Dimension(450, Integer.MAX_VALUE));
        this.setBorder(new EmptyBorder(20, 20, 20, 20));
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Ovladanie", SwingConstants.LEFT);
        title.setAlignmentX(LEFT_ALIGNMENT);
        this.add(title);
        this.add(Box.createRigidArea(new Dimension(0, 16)));

        this.colorPreview.setPreferredSize(new Dimension(180, 40));
        this.colorPreview.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        this.colorPreview.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        this.colorPreview.setBackground(Color.BLACK);
        this.colorPreview.setAlignmentX(LEFT_ALIGNMENT);
        this.add(this.colorPreview);
        this.add(Box.createRigidArea(new Dimension(0, 16)));

        this.addSliderSection("R", this.redSlider);
        this.addSliderSection("G", this.greenSlider);
        this.addSliderSection("B", this.blueSlider);

        JCheckBox largeCrossesCheckbox = new JCheckBox("Vacsi krizik");
        largeCrossesCheckbox.setAlignmentX(LEFT_ALIGNMENT);
        largeCrossesCheckbox.addActionListener(e -> this.parent.setLargeCrosses(largeCrossesCheckbox.isSelected()));
        this.add(Box.createRigidArea(new Dimension(0, 12)));
        this.add(largeCrossesCheckbox);

        JButton resetButton = new JButton("reset");
        resetButton.setAlignmentX(LEFT_ALIGNMENT);
        resetButton.addActionListener(e -> this.parent.resetCrosses());
        this.add(Box.createRigidArea(new Dimension(0, 12)));
        this.add(resetButton);

        updateColor();
    }

    private void addSliderSection(String name, JSlider slider) {
        JLabel label = new JLabel(name);
        label.setAlignmentX(LEFT_ALIGNMENT);
        slider.setAlignmentX(LEFT_ALIGNMENT);
        slider.addChangeListener(e -> updateColor());
        this.add(label);
        this.add(slider);
        this.add(Box.createRigidArea(new Dimension(0, 10)));
    }

    private static JSlider createSlider() {
        return new JSlider(0, 255, 0);
    }

    private void updateColor() {
        Color color = new Color(
                this.redSlider.getValue(),
                this.greenSlider.getValue(),
                this.blueSlider.getValue()
        );
        this.colorPreview.setBackground(color);
        this.parent.setSelectedColor(color);
    }
}

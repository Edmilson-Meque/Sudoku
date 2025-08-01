import javax.swing.*;
import java.awt.*;

public class CellUI extends JPanel {
    private JTextField textField;
    private boolean isFixed;

    public CellUI(CellData data) {
        setLayout(new BorderLayout());
        textField = new JTextField();
        isFixed = data.isFixed();

        if (data.getValue() != 0) {
            textField.setText(String.valueOf(data.getValue()));
            if (isFixed) {
                textField.setEditable(false);
                textField.setBackground(Color.LIGHT_GRAY);
            }
        }

        add(textField, BorderLayout.CENTER);
        setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }
}

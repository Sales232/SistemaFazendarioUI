import loginFrameSystem.LoginFrame;

import javax.swing.*;

void main() {
    SwingUtilities.invokeLater(() -> {
        new LoginFrame().setVisible(true);
    });
}
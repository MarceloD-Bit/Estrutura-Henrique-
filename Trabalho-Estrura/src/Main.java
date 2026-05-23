import view.JanelaPrincipal;

import javax.swing.*;

public static void main(String[] args) {

    SwingUtilities.invokeLater(() ->
            new JanelaPrincipal().setVisible(true)
    );
}

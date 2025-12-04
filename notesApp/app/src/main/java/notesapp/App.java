package notesapp;

import javax.swing.SwingUtilities;

public class App {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            NoteManager noteManager = new NoteManager();
            MainFrame mainFrame = new MainFrame(noteManager);
            mainFrame.setVisible(true);
        });
    }
}

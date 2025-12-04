package notesapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;

public class MainFrame extends JFrame {

    private final NoteManager noteManager;
    private Note currentNote;
    private final JTextArea textArea;
    private final JFileChooser fileChooser;

    public MainFrame(NoteManager noteManager) {
        this.noteManager = noteManager;
        this.currentNote = noteManager.createNewNote();

        this.textArea = new JTextArea();
        this.fileChooser = new JFileChooser();

        initUI();
    }

    private void initUI() {
        setTitle("Note App - " + currentNote.getFileNameOrUntitled());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        setJMenuBar(createMenuBar());
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");

        fileMenu.add(new JMenuItem(new AbstractAction("New") {
            @Override
            public void actionPerformed(ActionEvent e) {
                onNewNote();
            }
        }));

        fileMenu.add(new JMenuItem(new AbstractAction("Open...") {
            @Override
            public void actionPerformed(ActionEvent e) {
                onOpenNote();
            }
        }));

        fileMenu.addSeparator();

        fileMenu.add(new JMenuItem(new AbstractAction("Save") {
            @Override
            public void actionPerformed(ActionEvent e) {
                onSaveNote();
            }
        }));

        fileMenu.add(new JMenuItem(new AbstractAction("Save As...") {
            @Override
            public void actionPerformed(ActionEvent e) {
                onSaveNoteAs();
            }
        }));

        fileMenu.addSeparator();

        fileMenu.add(new JMenuItem(new AbstractAction("Exit") {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        }));

        menuBar.add(fileMenu);

        return menuBar;
    }

    private void onNewNote() {
        currentNote = noteManager.createNewNote();
        textArea.setText("");
        updateTitle();
    }

    private void onOpenNote() {
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                currentNote = noteManager.openNote(file);
                textArea.setText(currentNote.getContent());
                updateTitle();
            } catch (IOException ex) {
                showError("Failed to open file: " + ex.getMessage());
            }
        }
    }

    private void onSaveNote() {
        currentNote.setContent(textArea.getText());

        if (currentNote.getFilePath() == null) {
            onSaveNoteAs();
            return;
        }

        try {
            noteManager.saveNote(currentNote);
            updateTitle();
        } catch (IOException ex) {
            showError("Failed to save file: " + ex.getMessage());
        }
    }

    private void onSaveNoteAs() {
        currentNote.setContent(textArea.getText());

        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                noteManager.saveNoteAs(currentNote, file);
                updateTitle();
            } catch (IOException ex) {
                showError("Failed to save file: " + ex.getMessage());
            }
        }
    }

    private void updateTitle() {
        setTitle("Note App - " + currentNote.getFileNameOrUntitled());
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message,
                "Error", JOptionPane.ERROR_MESSAGE);
    }
}

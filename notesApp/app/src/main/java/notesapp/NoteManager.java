package notesapp;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class NoteManager {

    private final List<String> recentFiles;

    public NoteManager() {
        this.recentFiles = new ArrayList<>();
    }

    public Note createNewNote() {
        return new Note(null, "");
    }

    public Note openNote(File file) throws IOException {
        String content = Files.readString(file.toPath());
        Note note = new Note(file.getAbsolutePath(), content);
        addRecentFile(file.getAbsolutePath());
        return note;
    }

    public void saveNote(Note note) throws IOException {
        if (note.getFilePath() == null) {
            throw new IllegalStateException("File path is null. Use saveNoteAs first.");
        }
        Files.writeString(new File(note.getFilePath()).toPath(), note.getContent());
        addRecentFile(note.getFilePath());
    }

    public void saveNoteAs(Note note, File file) throws IOException {
        note.setFilePath(file.getAbsolutePath());
        saveNote(note);
    }

    private void addRecentFile(String path) {
        if (!recentFiles.contains(path)) {
            recentFiles.add(path);
        }
    }

    public List<String> getRecentFiles() {
        return recentFiles;
    }
}

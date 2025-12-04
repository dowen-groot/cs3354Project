package notesapp;

public class Note {
    private String filePath; // null if untitled
    private String content;

    public Note(String filePath, String content) {
        this.filePath = filePath;
        this.content = content;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getFileNameOrUntitled() {
        if (filePath == null || filePath.isEmpty()) {
            return "Untitled";
        }
        int idx = filePath.lastIndexOf(System.getProperty("file.separator"));
        if (idx >= 0 && idx < filePath.length() - 1) {
            return filePath.substring(idx + 1);
        }
        return filePath;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}

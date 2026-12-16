package ru.mirea.task24;

import javax.swing.*;
import java.awt.Font;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class TextDocument implements IDocument {
    private final JTextArea textArea = new JTextArea();
    private final JScrollPane view = new JScrollPane(textArea);
    private Path path;
    private String savedText;

    public TextDocument(Path path, String text) {
        this.path = path;
        savedText = text;
        textArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 16));
        textArea.setTabSize(4);
        textArea.setText(text);
        textArea.setCaretPosition(0);
    }

    @Override
    public JComponent getView() {
        return view;
    }

    @Override
    public Path getPath() {
        return path;
    }

    @Override
    public boolean isModified() {
        return !savedText.equals(textArea.getText());
    }

    @Override
    public void save(Path path) throws IOException {
        String text = textArea.getText();
        Files.writeString(path, text);
        this.path = path;
        savedText = text;
    }
}

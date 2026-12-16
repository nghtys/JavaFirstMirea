package ru.mirea.task24;

import javax.swing.JComponent;
import java.io.IOException;
import java.nio.file.Path;

public interface IDocument {
    JComponent getView();

    Path getPath();

    boolean isModified();

    void save(Path path) throws IOException;
}

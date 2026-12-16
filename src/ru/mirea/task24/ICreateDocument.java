package ru.mirea.task24;

import java.io.IOException;
import java.nio.file.Path;

public interface ICreateDocument {
    IDocument createNew();

    IDocument createOpen(Path path) throws IOException;
}

package ru.mirea.task24;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class CreateTextDocument implements ICreateDocument {
    @Override
    public IDocument createNew() {
        return new TextDocument(null, "");
    }

    @Override
    public IDocument createOpen(Path path) throws IOException {
        return new TextDocument(path, Files.readString(path));
    }
}

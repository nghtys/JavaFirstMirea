package ru.mirea.task21;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public final class DirectoryListing {
    private DirectoryListing() {
    }

    public static List<Path> listAndPrintFirstFive(Path directory) throws IOException {
        List<Path> entries;
        try (Stream<Path> children = Files.list(directory)) {
            entries = children.sorted(Comparator.comparing(path -> path.getFileName().toString())).toList();
        } catch (UncheckedIOException e) {
            throw e.getCause();
        }
        entries.stream().limit(5).forEach(path -> System.out.println(path.getFileName()));
        return entries;
    }
}

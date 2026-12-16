package ru.mirea.task24;

import javax.swing.*;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class Editor {
    private final JFrame frame = new JFrame();
    private final JFileChooser chooser = new JFileChooser();
    private final ICreateDocument factory;
    private IDocument document;

    public Editor(ICreateDocument factory) {
        this.factory = factory;
        JMenuBar menuBar = new JMenuBar();
        JMenu file = new JMenu("File");
        file.add(item("New", KeyEvent.VK_N, this::newDocument));
        file.add(item("Open", KeyEvent.VK_O, this::openDocument));
        file.add(item("Save", KeyEvent.VK_S, this::saveDocument));
        file.addSeparator();
        file.add(item("Exit", KeyEvent.VK_Q, this::exit));
        menuBar.add(file);
        frame.setJMenuBar(menuBar);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                exit();
            }
        });
        frame.setSize(700, 480);
        frame.setLocationRelativeTo(null);
        setDocument(factory.createNew());
    }

    private JMenuItem item(String title, int key, Runnable action) {
        JMenuItem item = new JMenuItem(title);
        item.setAccelerator(KeyStroke.getKeyStroke(key, InputEvent.CTRL_DOWN_MASK));
        item.addActionListener(event -> action.run());
        return item;
    }

    private void setDocument(IDocument document) {
        this.document = document;
        frame.setContentPane(document.getView());
        updateTitle();
        frame.revalidate();
        frame.repaint();
    }

    private void updateTitle() {
        Path path = document.getPath();
        frame.setTitle((path == null ? "Новый документ" : path.getFileName()) + " — Редактор");
    }

    private void newDocument() {
        if (confirmChanges()) {
            setDocument(factory.createNew());
        }
    }

    private void openDocument() {
        if (!confirmChanges() || chooser.showOpenDialog(frame) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        try {
            setDocument(factory.createOpen(chooser.getSelectedFile().toPath()));
        } catch (IOException e) {
            showError("Не удалось открыть файл", e);
        }
    }

    private boolean saveDocument() {
        Path path = document.getPath();
        if (path == null) {
            chooser.setSelectedFile(null);
            if (chooser.showSaveDialog(frame) != JFileChooser.APPROVE_OPTION) {
                return false;
            }
            path = chooser.getSelectedFile().toPath();
            if (Files.exists(path) && JOptionPane.showConfirmDialog(frame, "Заменить файл?",
                    "Сохранение", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
                return false;
            }
        }
        try {
            document.save(path);
            updateTitle();
            return true;
        } catch (IOException e) {
            showError("Не удалось сохранить файл", e);
            return false;
        }
    }

    private void showError(String message, IOException e) {
        JOptionPane.showMessageDialog(frame, message + "\n" + e.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
    }

    private boolean confirmChanges() {
        if (!document.isModified()) {
            return true;
        }
        int answer = JOptionPane.showConfirmDialog(frame, "Сохранить изменения?",
                "Редактор", JOptionPane.YES_NO_CANCEL_OPTION);
        return answer == JOptionPane.NO_OPTION || (answer == JOptionPane.YES_OPTION && saveDocument());
    }

    private void exit() {
        if (confirmChanges()) {
            frame.dispose();
        }
    }

    public void open() {
        frame.setVisible(true);
    }
}

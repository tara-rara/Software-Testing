package bll;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ExportCommand implements ICommand {
    private String content;
    private File file;

    public ExportCommand(String content, File file) {
        this.content = content;
        this.file = file;
    }

    @Override
    public boolean execute() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(content);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}

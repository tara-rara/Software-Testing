package bll;

import java.io.File;

public class ImportCommand implements ICommand {
    private IEditorBO bo;
    private File file;
    private String fileName;

    public ImportCommand(IEditorBO bo, File file, String fileName) {
        this.bo = bo;
        this.file = file;
        this.fileName = fileName;
    }

    @Override
    public boolean execute() {
        return bo.importTextFiles(file, fileName);
    }
}

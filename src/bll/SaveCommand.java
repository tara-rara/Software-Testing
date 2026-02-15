package bll;

public class SaveCommand implements ICommand {
    private IEditorBO bo;
    private String nameOfFile;
    private String content;

    public SaveCommand(IEditorBO bo, String nameOfFile, String content) {
        this.bo = bo;
        this.nameOfFile = nameOfFile;
        this.content = content;
    }

    @Override
    public boolean execute() {
        return bo.createFile(nameOfFile, content);
    }
}

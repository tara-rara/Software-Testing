package bll;

public class TransliterateCommand implements ICommand {
    private IEditorBO bo;
    private int pageId;
    private String arabicText;
    private String result;

    public TransliterateCommand(IEditorBO bo, int pageId, String arabicText) {
        this.bo = bo;
        this.pageId = pageId;
        this.arabicText = arabicText;
    }

    @Override
    public boolean execute() {
        result = bo.transliterate(pageId, arabicText);
        return result != null;
    }

    public String getResult() {
        return result;
    }
}

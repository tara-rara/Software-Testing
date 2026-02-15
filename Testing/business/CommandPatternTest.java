package business;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Map;

import bll.IEditorBO;
import bll.ImportCommand;
import bll.ExportCommand;
import bll.TransliterateCommand;
import dto.Documents;

public class CommandPatternTest {

    private IEditorBO stubBO;

    @BeforeEach
    public void setUp() {
        stubBO = new IEditorBO() {
            @Override
            public boolean createFile(String nameOfFile, String content) {
                return false;
            }

            @Override
            public boolean updateFile(int id, String fileName, int pageNumber, String content) {
                return false;
            }

            @Override
            public boolean deleteFile(int id) {
                return false;
            }

            @Override
            public boolean importTextFiles(File file, String fileName) {
                return fileName.equals("test.txt");
            }

            @Override
            public Documents getFile(int id) {
                return null;
            }

            @Override
            public List<Documents> getAllFiles() {
                return null;
            }

            @Override
            public String getFileExtension(String fileName) {
                return null;
            }

            @Override
            public String transliterate(int pageId, String arabicText) {
                return "Marhaba";
            }

            @Override
            public List<String> searchKeyword(String keyword) {
                return null;
            }

            @Override
            public Map<String, String> lemmatizeWords(String text) {
                return null;
            }

            @Override
            public Map<String, List<String>> extractPOS(String text) {
                return null;
            }

            @Override
            public Map<String, String> extractRoots(String text) {
                return null;
            }

            @Override
            public double performTFIDF(List<String> unSelectedDocsContent, String selectedDocContent) {
                return 0;
            }

            @Override
            public Map<String, Double> performPMI(String content) {
                return null;
            }

            @Override
            public Map<String, Double> performPKL(String content) {
                return null;
            }

            @Override
            public Map<String, String> stemWords(String text) {
                return null;
            }

            @Override
            public Map<String, String> segmentWords(String text) {
                return null;
            }
        };
    }

    @Test
    @DisplayName("Test ImportCommand execution")
    public void testImportCommand() {
        File file = new File("test.txt");
        String fileName = "test.txt";
        ImportCommand command = new ImportCommand(stubBO, file, fileName);

        assertTrue(command.execute(), "Command should execute successfully");
    }

    @Test
    @DisplayName("Test TransliterateCommand execution")
    public void testTransliterateCommand() {
        int pageId = 1;
        String arabicText = "مرحبا";
        TransliterateCommand command = new TransliterateCommand(stubBO, pageId, arabicText);

        assertTrue(command.execute(), "Command should return true on success");
        assertEquals("Marhaba", command.getResult(), "Result should match expected transliteration");
    }

    @Test
    @DisplayName("Test ExportCommand execution")
    public void testExportCommand() throws IOException {
        File tempFile = File.createTempFile("test_export", ".txt");
        tempFile.deleteOnExit();
        String content = "Hello World";
        ExportCommand export = new ExportCommand(content, tempFile);

        assertTrue(export.execute());
        String readContent = new String(Files.readAllBytes(tempFile.toPath()));
        assertEquals(content, readContent);
    }
}
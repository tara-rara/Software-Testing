package presentation;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import pl.FileImporter;
import bll.IEditorBO;
import java.io.File;
import java.util.List;
import java.util.Map;
import dto.Documents;

public class FileImporterTest {

    private FileImporter importer;
    private IEditorBO stubEditor;

    @BeforeEach
    public void setUp() {
        stubEditor = new IEditorBO() {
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
                return false;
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
                return null;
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
        importer = new FileImporter(stubEditor);
    }

    @Test
    @DisplayName("FileImporter initialization")
    public void testFileImporterInit() {
        assertNotNull(importer, "FileImporter should be initialized");
    }
}
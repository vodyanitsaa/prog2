import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Set;

public class GalleryGenerator {
    private final File rootDirectory;
    private final HtmlFormatter formatter;
    private final Set<String> supportedExtensions;
    private int directoryCount;
    private int imagePageCount;

    public GalleryGenerator(File rootDirectory) {
        this.rootDirectory = rootDirectory;
        this.formatter = new HtmlFormatter();
        this.supportedExtensions = Set.of(
                ".jpg", ".jpeg", ".png", ".gif", ".webp"
        );
    }

    public void generate() throws IOException {
        directoryCount = 0;
        imagePageCount = 0;

        System.out.println("INFO: Gyökérkönyvtár: " + rootDirectory.getAbsolutePath());

        RecursiveDir rootNode = new RecursiveDir(rootDirectory, 0);
        rootNode.scan(supportedExtensions);

        generateRecursive(rootNode);

        System.out.println("Kész! Feldolgozott mappák: " + directoryCount  + ", generált képoldalak: " + imagePageCount);
    }

    private void generateRecursive(RecursiveDir dir) throws IOException {
        System.out.println("DEBUG: Aktuális könyvtár: " + dir.getDirectory().getPath());

        File indexFile = new File(dir.getDirectory(), "index.html");
        String indexHtml = formatter.buildIndexHtml(dir);
        formatter.writeHtmlFile(indexFile, indexHtml);
        directoryCount++;

        List<ImageFile> images = dir.getImages();
        for (int i = 0; i < images.size(); i++) {
            ImageFile image = images.get(i);
            String imageHtml = formatter.buildImageHtml(dir, i);
            formatter.writeHtmlFile(image.getHtmlFile(), imageHtml);
            imagePageCount++;
        }

        for (RecursiveDir subDir : dir.getSubDirectories()) {
            generateRecursive(subDir);
        }
    }
}
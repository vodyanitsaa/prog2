import java.io.File;

public class ImageFile {
    private final File file;

    public ImageFile(File file) {
        this.file = file;
    }

    public File getFile() {
        return file;
    }

    public String getName() {
        return file.getName();
    }

    public String getHtmlFileName() {
        return file.getName() + ".html";
    }

    public File getHtmlFile() {
        return new File(file.getParentFile(), getHtmlFileName());
    }
}
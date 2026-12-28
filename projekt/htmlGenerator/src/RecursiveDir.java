import java.io.File;
import java.util.*;

public class RecursiveDir {
    private final File directory;
    private final int depth;
    private final List<RecursiveDir> subDirectories;
    private final List<ImageFile> images;

    public RecursiveDir(File directory, int depth) {
        this.directory = directory;
        this.depth = depth;
        this.subDirectories = new ArrayList<>();
        this.images = new ArrayList<>();
    }

    public void scan(Set<String> supportedExtensions) {
        File[] entries = directory.listFiles();
        if (entries == null) {
            return;
        }

        List<File> rawSubDirs = new ArrayList<>();
        List<File> rawImages = new ArrayList<>();

        for (File entry : entries) {
            if (entry.getName().startsWith(".")) {
                continue;
            }
            if (entry.isDirectory()) {
                rawSubDirs.add(entry);
            } else if (entry.isFile() && isSupportedImage(entry, supportedExtensions)) {
                rawImages.add(entry);
            }
        }

        rawSubDirs.sort(Comparator.comparing(File::getName));
        rawImages.sort(Comparator.comparing(File::getName));

        for (File imgFile : rawImages) {
            images.add(new ImageFile(imgFile));
        }

        for (File subDir : rawSubDirs) {
            RecursiveDir dir = new RecursiveDir(subDir, depth + 1);
            dir.scan(supportedExtensions);
            subDirectories.add(dir);
        }
    }

    private boolean isSupportedImage(File file, Set<String> supportedExtensions) {
        String lowerName = file.getName().toLowerCase();
        for (String ext : supportedExtensions) {
            if (lowerName.endsWith(ext)) {
                return true;
            }
        }
        return false;
    }

    public File getDirectory() {
        return directory;
    }

    public String getName() {
        return directory.getName();
    }

    public int getDepth() {
        return depth;
    }

    public boolean isRoot() {
        return depth == 0;
    }

    public String getRelativeRootIndexPath() {
        if (isRoot()) {
            return "index.html";
        }
        return "../".repeat(depth) + "index.html";
    }

    public List<RecursiveDir> getSubDirectories() {
        return subDirectories;
    }

    public List<ImageFile> getImages() {
        return images;
    }
}
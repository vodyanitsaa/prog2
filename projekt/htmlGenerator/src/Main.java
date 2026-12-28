import java.io.File;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Hiba: Adja meg egy könyvtár elérési útját argumentumként!");
            System.err.println("Használat: java -cp bin Main <könyvtár_elérési_út>");
            System.exit(1);
        }

        if (args.length > 1) {
            System.err.println("Hiba: Egyszerre csak egy könyvtár adható meg! (Szóközös útvonalnál használjon idézőjelet.)");
            System.exit(1);
        }

        File rootDir = new File(args[0]);

        if (!rootDir.exists()) {
            System.err.println("Hiba: A megadott útvonal nem létezik: " + args[0]);
            System.exit(1);
        }

        if (rootDir.isFile()) {
            System.err.println("Hiba: A megadott argumentum egy fájl, nem könyvtár: " + args[0]);
            System.exit(1);
        }

        if (!rootDir.isDirectory()) {
            System.err.println("Hiba: A megadott argumentum nem érvényes könyvtár: " + args[0]);
            System.exit(1);
        }

        try {
            GalleryGenerator generator = new GalleryGenerator(rootDir);
            generator.generate();
        } catch (IOException e) {
            System.err.println("Hiba történt a HTML fájlok generálása közben!");
            System.exit(1);
        }
    }
}
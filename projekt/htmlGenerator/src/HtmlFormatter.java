import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;

public class HtmlFormatter {

    public String buildIndexHtml(RecursiveDir dir) {
        String rootLink = dir.getRelativeRootIndexPath();
        String title = escapeHtml(dir.getName());
        String dirItems = buildDirectoryListItems(dir);
        String imageItems = buildImageListItems(dir);

        return """
                <!DOCTYPE html>
                <html lang="hu">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>%s</title>
                    <style>
                %s
                    </style>
                </head>
                <body>
                    <h1><a href="%s">Kezdőoldal</a></h1>
                    <hr>
                    <h2>Directories:</h2>
                    <ul>
                %s
                    </ul>
                    <hr>
                    <h2>Images:</h2>
                    <ul>
                %s
                    </ul>
                </body>
                </html>
                """.formatted(title, buildCss(), rootLink, dirItems, imageItems);
    }

    private String buildCss() {
        return """
                        body {
                            background-color: #f4effa;
                            color: #3b1d5a;
                            font-family: sans-serif;
                            font-size: 18px;
                            max-width: 960px;
                            margin: 20px auto;
                            padding: 0 16px;
                            line-height: 1.5;
                        }
                        h1 {
                            font-size: 1.4rem;
                            margin-bottom: 10px;
                        }
                        h2 {
                            font-size: 1.05rem;
                            margin: 14px 0 8px;
                        }
                        a {
                            color: #6a1b9a;
                            text-decoration: none;
                        }
                        a:visited {
                            color: #8e5ea2;
                        }
                        a:hover {
                            color: #4a148c;
                            text-decoration: underline;
                        }
                        hr {
                            border: none;
                            border-top: 1px solid #d1c4e9;
                            margin: 14px 0;
                        }
                        ul {
                            padding-left: 20px;
                            margin: 6px 0;
                        }
                        li {
                            margin: 2px 0;
                        }
                        .nav {
                            display: flex;
                            align-items: center;
                            gap: 14px;
                            margin: 12px 0;
                            font-size: 0.95rem;
                        }
                        .image-box {
                            position: relative;
                            display: inline-block;
                            max-width: 100%;
                        }
                        .image-box img {
                            display: block;
                            max-width: 100%;
                            max-height: 80vh;
                            height: auto;
                            border: 2px solid #d1c4e9;
                            border-radius: 4px;
                        }
                        .image-box .zone {
                            position: absolute;
                            top: 0;
                            bottom: 0;
                            width: 50%;
                        }
                        .image-box .zone-prev {
                            left: 0;
                        }
                        .image-box .zone-next {
                            right: 0;
                        }
                        .nav .disabled {
                            color: #b39ddb;
                            cursor: default;
                        }
                """;
    }

    public String buildImageHtml(RecursiveDir dir, int currentIndex) {
        List<ImageFile> images = dir.getImages();
        int total = images.size();

        ImageFile current = images.get(currentIndex);
        boolean hasPrev = currentIndex > 0;
        boolean hasNext = currentIndex < total - 1;

        String rootLink = dir.getRelativeRootIndexPath();
        String currentNameEscaped = escapeHtml(current.getName());
        String currentSrcEncoded = encodeUrlSegment(current.getName());

        String prevNavHtml;
        String prevZoneHtml;
        if (hasPrev) {
            String prevHref = encodeUrlSegment(images.get(currentIndex - 1).getHtmlFileName());
            prevNavHtml = "<a href=\"%s\">&lt;&lt; Előző</a>".formatted(prevHref);
            prevZoneHtml = "<a class=\"zone zone-prev\" href=\"%s\" title=\"Előző kép\"></a>".formatted(prevHref);
        } else {
            prevNavHtml = "<span class=\"disabled\">&lt;&lt; Előző</span>";
            prevZoneHtml = "";
        }

        String nextNavHtml;
        String nextZoneHtml;
        if (hasNext) {
            String nextHref = encodeUrlSegment(images.get(currentIndex + 1).getHtmlFileName());
            nextNavHtml = "<a href=\"%s\">Következő &gt;&gt;</a>".formatted(nextHref);
            nextZoneHtml = "<a class=\"zone zone-next\" href=\"%s\" title=\"Következő kép\"></a>".formatted(nextHref);
        } else {
            nextNavHtml = "<span class=\"disabled\">Következő &gt;&gt;</span>";
            nextZoneHtml = "";
        }

        return """
                <!DOCTYPE html>
                <html lang="hu">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>%s</title>
                    <style>
                %s
                    </style>
                </head>
                <body>
                    <h1><a href="%s">Start Page</a></h1>
                    <hr>
                    <p><a href="index.html">^^ Vissza a mappába</a></p>
                    <div class="nav">
                        %s
                        <strong>%s (%d / %d)</strong>
                        %s
                    </div>
                    <div class="image-box">
                        <img src="%s" alt="%s">
                        %s
                        %s
                    </div>
                </body>
                </html>
                """.formatted(
                currentNameEscaped,
                buildCss(),
                rootLink,
                prevNavHtml,
                currentNameEscaped,
                currentIndex + 1,
                total,
                nextNavHtml,
                currentSrcEncoded,
                currentNameEscaped,
                prevZoneHtml,
                nextZoneHtml
        );
    }


    public void writeHtmlFile(File targetFile, String htmlContent) throws IOException {
        Files.writeString(targetFile.toPath(), htmlContent, StandardCharsets.UTF_8);
    }

    private String buildDirectoryListItems(RecursiveDir dir) {
        StringBuilder sb = new StringBuilder();

        if (!dir.isRoot()) {
            sb.append("        <li><a href=\"../index.html\">&lt;&lt; (..)</a></li>\n");
        }

        for (RecursiveDir subDir : dir.getSubDirectories()) {
            String href = encodeUrlSegment(subDir.getName()) + "/index.html";
            String label = escapeHtml(subDir.getName());
            sb.append("        <li><a href=\"")
                    .append(href)
                    .append("\">")
                    .append(label)
                    .append("</a></li>\n");
        }

        if (sb.isEmpty()) {
            sb.append("        <li><em>(Üres)</em></li>\n");
        }

        return sb.toString().stripTrailing();
    }

    private String buildImageListItems(RecursiveDir dir) {
        StringBuilder sb = new StringBuilder();

        for (ImageFile image : dir.getImages()) {
            String href = encodeUrlSegment(image.getHtmlFileName());
            String label = escapeHtml(image.getName());
            sb.append("        <li><a href=\"")
                    .append(href)
                    .append("\">")
                    .append(label)
                    .append("</a></li>\n");
        }

        if (sb.isEmpty()) {
            sb.append("        <li><em>(Nincsenek képek a mappában)</em></li>\n");
        }

        return sb.toString().stripTrailing();
    }

    public String encodeUrlSegment(String segment) {
        return URLEncoder.encode(segment, StandardCharsets.UTF_8)
                .replace("+", "%20");
    }

    public String escapeHtml(String text) {
        return text
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
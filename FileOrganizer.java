import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class FileOrganizer {

    private static final String DOWNLOADS =
            System.getProperty("user.home") + File.separator + "Downloads";

    private static final Map<String, String> CATEGORIES = new HashMap<>();

    static {
        addCategory("Images",
                ".jpg", ".jpeg", ".png", ".gif", ".bmp",
                ".webp", ".svg", ".ico", ".tiff", ".tif");

        addCategory("Videos",
                ".mp4", ".mkv", ".avi", ".mov",
                ".wmv", ".flv", ".webm", ".m4v");

        addCategory("Documents",
                ".pdf", ".doc", ".docx", ".txt",
                ".odt", ".rtf", ".tex");

        addCategory("Data",
                ".csv", ".xls", ".xlsx", ".ods",
                ".json", ".xml");

        addCategory("Presentations",
                ".ppt", ".pptx", ".odp");

        addCategory("Code",
                ".py", ".c", ".cpp", ".h", ".hpp",
                ".java", ".js", ".ts", ".html", ".css",
                ".php", ".sql", ".sh", ".bash", ".rs",
                ".go", ".rb", ".swift", ".kt", ".kts", ".cs");

        addCategory("Music",
                ".mp3", ".wav", ".flac", ".aac",
                ".ogg", ".m4a", ".opus");

        addCategory("Archives",
                ".zip", ".rar", ".7z", ".tar",
                ".gz", ".bz2", ".xz");

        addCategory("Applications",
                ".deb", ".rpm", ".appimage",
                ".exe", ".msi");
    }

    private static void addCategory(String category, String... extensions) {
        for (String extension : extensions) {
            CATEGORIES.put(extension.toLowerCase(), category);
        }
    }

    private static String getCategory(String fileName) {
        int dot = fileName.lastIndexOf('.');

        if (dot <= 0) {
            return "Others";
        }

        String extension = fileName.substring(dot).toLowerCase();

        return CATEGORIES.getOrDefault(extension, "Others");
    }

    private static Path getUniqueDestination(Path folder, String fileName) {

        Path destination = folder.resolve(fileName);

        if (!Files.exists(destination)) {
            return destination;
        }

        int dot = fileName.lastIndexOf('.');

        String name;
        String extension;

        if (dot > 0) {
            name = fileName.substring(0, dot);
            extension = fileName.substring(dot);
        } else {
            name = fileName;
            extension = "";
        }

        int counter = 1;

        while (true) {

            String newName =
                    name + "_" + counter + extension;

            destination = folder.resolve(newName);

            if (!Files.exists(destination)) {
                return destination;
            }

            counter++;
        }
    }

    private static void organizeFiles() {

        Path downloads = Paths.get(DOWNLOADS);

        if (!Files.exists(downloads) ||
            !Files.isDirectory(downloads)) {

            System.out.println(
                    "Error: Downloads directory not found."
            );

            return;
        }

        int movedFiles = 0;
        int skippedFiles = 0;

        try (DirectoryStream<Path> files =
                     Files.newDirectoryStream(downloads)) {

            for (Path file : files) {

                if (Files.isDirectory(file)) {
                    continue;
                }

                if (Files.isSymbolicLink(file)) {
                    continue;
                }

                String fileName =
                        file.getFileName().toString();

                String category =
                        getCategory(fileName);

                Path categoryFolder =
                        downloads.resolve(category);

                try {

                    Files.createDirectories(categoryFolder);

                    Path destination =
                            getUniqueDestination(
                                    categoryFolder,
                                    fileName
                            );

                    Files.move(
                            file,
                            destination,
                            StandardCopyOption.ATOMIC_MOVE
                    );

                    System.out.println(
                            "[" + category + "] " + fileName
                    );

                    movedFiles++;

                } catch (AtomicMoveNotSupportedException e) {

                    try {

                        Files.move(file, destinationFallback(
                                categoryFolder,
                                fileName
                        ));

                        System.out.println(
                                "[" + category + "] " + fileName
                        );

                        movedFiles++;

                    } catch (IOException error) {

                        System.out.println(
                                "[Skipped] " + fileName
                        );

                        skippedFiles++;
                    }

                } catch (IOException e) {

                    System.out.println(
                            "[Skipped] " + fileName
                    );

                    skippedFiles++;
                }
            }

        } catch (IOException e) {

            System.out.println(
                    "Error reading Downloads folder: "
                            + e.getMessage()
            );

            return;
        }

        System.out.println();
        System.out.println("=============================================");
        System.out.println("        DOWNLOADS FILE ORGANIZER");
        System.out.println("=============================================");
        System.out.println("Files moved:   " + movedFiles);
        System.out.println("Files skipped: " + skippedFiles);
        System.out.println("Organization complete!");
        System.out.println("=============================================");
    }

    private static Path destinationFallback(
            Path folder,
            String fileName) {

        return getUniqueDestination(folder, fileName);
    }

    public static void main(String[] args) {

        System.out.println("=============================================");
        System.out.println("        DOWNLOADS FILE ORGANIZER");
        System.out.println("=============================================");
        System.out.println();
        System.out.println("Organizing: " + DOWNLOADS);
        System.out.println();

        organizeFiles();
    }
}
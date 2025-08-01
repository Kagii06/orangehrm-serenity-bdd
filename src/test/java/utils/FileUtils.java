package utils;

import java.io.File;

public class FileUtils {

    /***
     * The method to check if the file exists or not
     * @return true if file existed or returns false otherwise
     */
    public static Boolean isFileExist(String path) {
        File downloadFile = new File(path);
        return downloadFile.exists();
    }

    /***
     * The method to delete file if file is existed
     */
    public static void deleteFileExisted(String path) {
        File downloadFile = new File(path);
        if (isFileExist(path)) {
            downloadFile.delete();
        }
    }

    /***
     * The method to check that the file is existed in folder or not
     * @param path : path to folder you want to check
     * @param fileName: the name of file you want to check
     * @return true if file is existed or vice versa
     */
    public static Boolean checkFiles(String path, String fileName) {
        File dir = new File(path);

        while (dir.exists() && dir.isDirectory()) {
            File[] files = dir.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.getName().equals(fileName)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}






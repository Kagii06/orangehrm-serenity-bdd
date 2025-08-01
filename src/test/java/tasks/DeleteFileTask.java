package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import utils.FileUtils;

public class DeleteFileTask implements Task {

    private final String path;

    public DeleteFileTask(String path) {
        this.path = path;
    }

    public static DeleteFileTask deleteFile(String path) {
        return new DeleteFileTask(path);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        FileUtils.deleteFileExisted(path);
    }
}

package tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;

import interactions.Actions;
import interactions.IWaits;

import static constants.Paths.PATH_UPLOAD_IMAGE;
import static ui.BuzzPage.*;

public class UploadPhoto {

    /***
     * @param content: the content of the post
     * @param image: the image of the post
     * @return A Performable
     */
    public static Performable withInformationPost(String content, String image) {
        return Task.where("{0} upload photo",
                    Actions.enterField(content, POST_CONTENT),
                    Actions.enterDataInFIeld(INPUT_IMG, PATH_UPLOAD_IMAGE + image),
                    Actions.clickOnElement(BTN_SHARE),
                    IWaits.iconLoadingPresent(5)
            );
    }
}

package tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import interactions.Actions;
import interactions.IWaits;

import static constants.Paths.DOWNLOAD_PATH;
import static ui.RecruitmentPage.*;

public class Download {

    public static Performable fileCV(String CandidateName, String FileCV) {
        return Task.where("{0} download file " ,
                //delete file is existed in the folder
                DeleteFileTask.deleteFile(DOWNLOAD_PATH + "\\" + FileCV),
                //search the candidate you want to download file cv
                Search.byKeywordToOption(CandidateName, TXT_CANDIDATE_NAME, OPT_CANDIDATE_NAME.of(CandidateName), BTN_SEARCH),
                //wait load the page
                IWaits.iconLoadingPresent(5),
                //click the icon download file of candidate you want to download
                Actions.clickOnElement(IC_DOWNLOAD.of(CandidateName)));
    }
}

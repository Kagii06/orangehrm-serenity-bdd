package test;

import browsers.BrowserManage;
import interactions.Actions;
import interactions.IWaits;
import net.serenitybdd.annotations.Title;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.aggregator.ArgumentsAccessor;
import org.junit.jupiter.params.provider.CsvFileSource;
import questions.Questions;
import questions.VerifyInformationAccount;
import questions.VerifyInformationUser;
import tasks.*;
import ui.MyInfoPage;

import static constants.KeyValue.VIEW_SYSTEM_URL;
import static constants.MenuBar.*;
import static constants.Paths.DOWNLOAD_PATH;
import static model.Account.getAccountInfo;
import static model.Users.getUserInfo;
import static net.serenitybdd.screenplay.GivenWhenThen.*;
import static ui.AdminPage.*;
import static ui.BuzzPage.*;
import static ui.MyInfoPage.IC_LOADING;
import static ui.MyInfoPage.NOTIFICATION_SUCCESS;
import static utils.FileUtils.checkFiles;

@ExtendWith(SerenityJUnit5Extension.class)
public class OrangeHRMTest extends BaseTest {

    @Test
    @Title("Search User In Admin Page")
    @Tag("TC01")
    void TC01_searchUser() {
        givenThat(kag).attemptsTo(
                Navigate.toMenuPage(ADMIN.getMenu())
        );
        when(kag).attemptsTo(
                Search.byKeyword("Admin", TXT_USERNAME, BTN_SEARCH)
        );
        then(kag).attemptsTo(
                Ensure.that(FIND_NAME.of("Admin")).isDisplayed()
        );
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/data_test/tc02_user.csv", numLinesToSkip = 1)
        // Skips the header row
    void TC02_updateUser(ArgumentsAccessor args) {
        // Step 1: Navigate to the My Info page
        givenThat(kag).attemptsTo(
                Navigate.toMenuPage(MYINFO.getMenu())
        );

        // Step 2: Perform update and click Save
        when(kag).attemptsTo(
                UpdateUser.withInformation(getUserInfo(args)),
                Actions.clickOnElement(MyInfoPage.BTN_SAVE)
        );

        // Step 3: Validate the results
        then(kag).attemptsTo(
                Questions.verifyIconVisible(IC_LOADING),  // Check that the loading icon is visible
                Questions.verifyIconVisible(NOTIFICATION_SUCCESS),  // Check that the success notification is visible
                VerifyInformationUser.withResult(getUserInfo(args))  // Verify that the user information was updated correctly
        );
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/data_test/tc03_post.csv", numLinesToSkip = 1)
    void TC03_uploadPhotoPost(String content, String image) {

        givenThat(kag).attemptsTo(
                Navigate.toMenuPage(BUZZ.getMenu())
                );

        andThat(kag).attemptsTo(
                Actions.clickOnElement(BTN_SHARE_PHOTO),
                Questions.verifyElementDisplay(PU_SHARE_PHOTO),
                Actions.clickOnElement(BTN_SHARE_PHOTO),
                Questions.verifyElementDisplay(TA_CONTENT_POST.of("What's on your mind?"))
        );

        when(kag).attemptsTo(
                UploadPhoto.withInformationPost(content, image)
        );

        then(kag).attemptsTo(
                IWaits.iconLoadingPresent(5),
                Ensure.that(Text.of(LBL_CONTENT_RESULT)).isEqualTo(content)
        );
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/data_test/tc04_account.csv", numLinesToSkip = 1)
    void TC04_addUser(ArgumentsAccessor args) {

        givenThat(kag).attemptsTo(
                Navigate.toMenuPage(ADMIN.getMenu()),
                Actions.clickOnElement(BTN_ADD),
                BrowserManage.openNewTab(VIEW_SYSTEM_URL)
        );
        when(kag).attemptsTo(
                AddUser.withInformationUser(getAccountInfo(args)),
                BrowserManage.switchToTabByIndex(1),
                BrowserManage.freshPage()
        );
        then(kag).attemptsTo(
                VerifyInformationAccount.withResult(getAccountInfo(args))
        );
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/data_test/tc05_candidate.csv", numLinesToSkip = 1)
    void TC05_downloadFileCandidate(String candidateName, String fileCV) {
        givenThat(kag).attemptsTo(
                Navigate.toMenuPage(RECRUITMENT.getMenu())
        );
        when(kag).attemptsTo(
                Download.fileCV(candidateName, fileCV)
        );
        then(kag).attemptsTo(
                Ensure.that(checkFiles(DOWNLOAD_PATH, fileCV)).isTrue()
        );
    }
}


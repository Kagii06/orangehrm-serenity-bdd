package ui;

import net.serenitybdd.screenplay.targets.Target;

public class RecruitmentPage {
    public static Target TXT_CANDIDATE_NAME = Target.the("the candidate name field").locatedBy("//label[text()='Candidate Name']/../..//input");
    public static Target BTN_SEARCH = Target.the("the search button").locatedBy("//button[text()=' Search ']");
    public static Target IC_DOWNLOAD = Target.the("the download icon").locatedBy("//div[contains(text(),'{0}')]/../..//i[contains(@class,'bi-download')]");
    public static Target OPT_CANDIDATE_NAME = Target.the("the candidate name option").locatedBy("//div[@role='listbox']//span[contains(text(),'{0}')]");
}

package ui;

import net.serenitybdd.screenplay.targets.Target;

public class BuzzPage {
    public static Target BTN_SHARE_PHOTO = Target.the("The Share Photo button").locatedBy("//button[text()=' Share Photos']");
    public static Target PU_SHARE_PHOTO = Target.the("The Share Photo popup").locatedBy("//div[@role='document']");
    public static Target POST_CONTENT = Target.the("The post content").locatedBy("//div[@role='document']//textarea[@placeholder=\"What's on your mind?\"]");
    public static Target INPUT_IMG = Target.the("The ").locatedBy("//input[@type='file']");
    public static Target BTN_SHARE = Target.the("The Share button").locatedBy("//button[text()=\" Share \"]");
    public static Target LBL_CONTENT_RESULT = Target.the("The content result label").locatedBy("//p[contains(@class,'post-body-text')]");
    public static Target TA_CONTENT_POST = Target.the("The content result label").locatedBy("//div[@role='document']//textarea[@placeholder=\"{0}\"]");}

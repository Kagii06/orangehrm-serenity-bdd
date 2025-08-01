package constants;

public enum MenuBar {
    ADMIN("Admin"),
    PIM("Pim"),
    LEAVE("Leave"),
    TIME("Time"),
    RECRUITMENT("Recruitment"),
    MYINFO("My Info"),
    PERFORMANCE("Performance"),
    DASHBOARD("Dashboard"),
    DIRECTORY("Directory"),
    MAINTENANCE("Maintenance"),
    CLAIM("Claim"),
    BUZZ("Buzz");
    private final String menu;

    // Constructor to assign value to each enum constant
    MenuBar(String menu) {
        this.menu = menu;
    }

    // Getter method to get the name of each enum constant
    public String getMenu() {
        return menu;
    }
}

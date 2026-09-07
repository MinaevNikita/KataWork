public enum Day {
    MONDAY("Понедельник", false),
    TUESDAY("Вторник", false),
    WEDNESDAY("Среда", false),
    THURSDAY("Четверг", false),
    FRIDAY("Пятница", false),
    SATURDAY("Суббота", true),
    SUNDAY("Воскресенье", true);

    private final String rusName;
    private final boolean isWeekend;

    Day(String rusName, boolean isWeekend) {
        this.rusName = rusName;
        this.isWeekend = isWeekend;
    }

    public boolean isWeekend() {
        return isWeekend;
    }

    public String getRusName() {
        return rusName;
    }
}



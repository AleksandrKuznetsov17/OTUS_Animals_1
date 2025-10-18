package programm.animals.menu;

public enum Commands {
    ADD,
    LIST,
    QUIT;

    public static Commands fromInput(String command) {
        try {
            return Commands.valueOf(command.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}

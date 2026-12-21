// Creation Date: December 21, 2026. at 5:30 PM
// Last Modified: December 21, 2026. at  5:47 PM

public class main {
    // =========================== CLASS VARIABLES =========================== \\

    // =========================== MAIN =========================== \\
    public static void main(String[] args) {
        String text = "hello world";

        System.out.println(applyFormat(text, new TextFormatter() {
            @Override public String format(String text) {
                return text.toUpperCase();
            }
        }));
        System.out.println(applyFormat(text, new TextFormatter() {
            @Override public String format(String text) {
                return "["+text+"]";
            }
        }));
        System.out.println(applyFormatTwice(text, new TextFormatter() {
            @Override public String format(String text) {
                return "["+text+"]";
            }
        }));
        System.out.println(applyFormatTwice(text, new TextFormatter() {
            @Override public String format(String text) {
                return text.toUpperCase();
            }
        }));

    }

    // =========================== METHODS =========================== \\
    public static String applyFormat(String text, TextFormatter formatter) {
        return formatter.format(text);
    }
    public static String applyFormatTwice(String text, TextFormatter formatter) {
        return formatter.formatTwice(text);
    }

}

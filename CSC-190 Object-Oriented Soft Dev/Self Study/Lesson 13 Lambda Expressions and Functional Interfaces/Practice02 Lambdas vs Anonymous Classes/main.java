// Creation Date: December 21, 2026. at 5:50 PM
// Last Modified: December 22, 2026. at  4:22 PM


public class main {
    // =========================== CLASS VARIABLES =========================== \\

    // =========================== MAIN =========================== \\
    public static void main(String[] args) {
        // ====[ANONYMOUS CLASS]====
        // NOTE: Basically just creates a class and change its abstract method into another thind
        TextFormatter bracketAnon = new TextFormatter() {
            @Override public String format(String text) {
                return "["+text+"]";
            }
            // CLAUDE: the anonymous class from Practice 1: "hello" becomes "[hello]"
        };

        // ====[LAMBDAS]====
        // NOTE: Just a shortcut to implement abstract methods from the interface
        TextFormatter bracketLambda = text -> "["+text+"]" /* CLAUDE: write it as a one-line lambda */;

        // ====[PRINT]====
        System.out.println(bracketLambda.format("hello"));
        System.out.println(bracketAnon.format("hello"));


        // ===========================>>>> STEP 2 FOR CLAUDE
        TextFormatter reverse = text -> {
            return new StringBuilder(text).reverse().toString();
        };

        System.out.println(reverse.format("hello"));

        // ===========================>>>> STEP 3 FOR CLAUDE
        System.out.println(applyFormat("hello world", text -> { // if the object has more parameter has more variables inside of it, it wouldnt just be text ->, it would be (text 1, text2) ->
            StringBuilder sb = new StringBuilder(text);

            for (int i = 0; i < sb.length(); i++) {
                if (sb.charAt(i) == ' ') {
                    sb.setCharAt(i, '-');
                }
            }

            return sb.toString();
        }));

        // ===========================>>>> STEP 4 FOR CLAUDE
        String prefix = ">> ";

        TextFormatter addPrefix = text -> prefix+" "+text;
        System.out.println(applyFormat("hello world", addPrefix));
        // prefix = "-- ";
        // NOTE: Variables that are used inside Lambdas are final, a final variable does not change (part of programming rules)

        // ===========================>>>> STEP 6 FOR CLAUDE
        System.out.println(bracketLambda.formatTwice("hello world"));

    }

    // =========================== METHODS =========================== \\
    public static String applyFormat(String text, TextFormatter tf) {
        return tf.format(text);
    }


}

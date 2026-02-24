public class UC6_Banner {

    // Helper method to build pattern for letter O
    static String[] getOPattern() {
        return new String[]{
                "  *****  ",
                " *       *",
                "*         *",
                "*         *",
                "*         *",
                " *       *",
                "  *****  "
        };
    }

    // Helper method to build pattern for letter P
    static String[] getPPattern() {
        return new String[]{
                " ******  ",
                " *      *",
                " *      *",
                " ******  ",
                " *       ",
                " *       ",
                " *       "
        };
    }

    // Helper method to build pattern for letter S
    static String[] getSPattern() {
        return new String[]{
                "  *****  ",
                " *       ",
                " *       ",
                "  *****  ",
                "        *",
                "        *",
                "  *****  "
        };
    }

    public static void main(String[] args) {

        String[] O1 = getOPattern();
        String[] O2 = getOPattern();
        String[] P  = getPPattern();
        String[] S  = getSPattern();

        for (int i = 0; i < 7; i++) {
            System.out.println(O1[i] + "  " + O2[i] + "  " + P[i] + "  " + S[i]);
        }
    }
}
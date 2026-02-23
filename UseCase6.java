public class OOPSBannerApp {

    public static String[] getOpattern() {
        return new String[] {
            " ***** ",
            "*     *",
            "*     *",
            "*     *",
            "*     *",
            "*     *",
            " ***** "
        };
    }

    public static String[] getPpattern() {
        return new String[] {
            " ***** ",
            "*     *",
            "*     *",
            " ***** ",
            "*      ",
            "*      ",
            "*      "
        };
    }

    public static String[] getSpattern() {
        return new String[] {
            " ***** ",
            "*     *",
            "*      ",
            " ***** ",
            "      *",
            "*     *",
            " ***** "
        };
    }

    public static void main(String[] args) {
        String[] oPattern = getOpattern();
        String[] pPattern  = getPpattern();
        String[] sPattern  = getSpattern();

        // Print row by row, concatenating each letter’s line
        for (int i = 0; i < oPattern.length; i++) {
            System.out.println(oPattern[i] + "   " + oPattern[i] + "   " + pPattern[i] + "   " + sPattern[i]);
        }
    }
}

/**
 * OOPSBannerApp is the main class to create a banner for the letters O, O, P, S
 * using character patterns defined in the inner static class CharacterPatternMap.
 */
public class OOPSBannerApp {

    /**
     * Main method to run the banner application.
     *
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        StringBuilder banner = new StringBuilder();
        char[] letters = {'O', 'O', 'P', 'S'};
        
        for (char letter : letters) {
            banner.append(CharacterPatternMap.getPattern(letter));
            banner.append("\n");
        }
        
        System.out.println(banner.toString());
    }

    /**
     * Inner static class to map characters to their respective patterns.
     */
    static class CharacterPatternMap {
        
        /**
         * Returns the character pattern for the given letter.
         *
         * @param letter The letter to get the pattern for
         * @return The string representation of the character pattern
         */
        public static String getPattern(char letter) {
            switch (letter) {
                case 'O':
                    return "  ***  \n *   *  \n*     * \
 *   *  \n  ***  ";
                case 'P':
                    return "****   \n*   *  \n****   \n*      \n*      ";
                case 'S':
                    return "  ***  \n *      \n  ***  \n      * \n  ***  ";
                default:
                    return "";
            }
        }
    }
}
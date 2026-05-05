public class RunLengthEncoding {

    /**
     * Compresses the input string using Run-Length Encoding (RLE)
     * Example: "AAABBC" -> "A3B2C1"
     */
    public static String compress(String input) {
        if (input == null || input.length() == 0) {
            return "";
        }

        StringBuffer compressed = new StringBuffer();
        int count = 1;

        // Traverse the string
        for (int i = 1; i <= input.length(); i++) {
            // If next character is same, increment count
            if (i < input.length() && input.charAt(i) == input.charAt(i - 1)) {
                count++;
            } else {
                // Append character and its count
                compressed.append(input.charAt(i - 1));
                compressed.append(count);
                count = 1; // reset count
            }
        }
        return compressed.toString();
    }

    /**
     * Decompresses an RLE-compressed string
     * Example: "A3B2C1" -> "AAABBC"
     */
    public static String decompress(String compressed) {
        if (compressed == null || compressed.length() == 0) {
            return "";
        }

        StringBuffer decompressed = new StringBuffer();
        int i = 0;

        while (i < compressed.length()) {

            // Expect a character
            if (!Character.isUpperCase(compressed.charAt(i))) {
                throw new IllegalArgumentException(
                        "Invalid format: Expected an uppercase letter at position " + i);
            }

            char ch = compressed.charAt(i);
            i++;

            // Expect one or more digits (count)
            if (i >= compressed.length() || !Character.isDigit(compressed.charAt(i))) {
                throw new IllegalArgumentException(
                        "Invalid format: Missing count for character " + ch);
            }

            int count = 0;
            while (i < compressed.length() && Character.isDigit(compressed.charAt(i))) {
                count = count * 10 + (compressed.charAt(i) - '0');
                i++;
            }

            // Append character count times
            for (int j = 0; j < count; j++) {
                decompressed.append(ch);
            }
        }
        return decompressed.toString();
    }

    /**
     * Main method demonstrating compression and decompression
     * Input is taken as a command-line argument
     */
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Please provide an input string as a command-line argument.");
            return;
        }

        String input = args[0];
        System.out.println("Original String     : " + input);

        String compressed = compress(input);
        System.out.println("Compressed String   : " + compressed);

        try {
            String decompressed = decompress(compressed);
            System.out.println("Decompressed String : " + decompressed);
        } catch (IllegalArgumentException e) {
            System.out.println("Error during decompression: " + e.getMessage());
        }
    }
}

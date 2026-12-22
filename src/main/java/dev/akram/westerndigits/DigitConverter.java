package dev.akram.westerndigits;

/**
 * Converts Arabic-Indic and Eastern Arabic/Persian numerals to ASCII digits.
 */
public final class DigitConverter {
    private DigitConverter() {
    }

    public static String toAsciiDigits(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        StringBuilder result = null;

        for (int i = 0; i < input.length(); i++) {
            char original = input.charAt(i);
            char converted = original;

            // Arabic-Indic digits: U+0660..U+0669
            if (original >= '\u0660' && original <= '\u0669') {
                converted = (char) ('0' + (original - '\u0660'));
            }
            // Eastern Arabic/Persian digits: U+06F0..U+06F9
            else if (original >= '\u06F0' && original <= '\u06F9') {
                converted = (char) ('0' + (original - '\u06F0'));
            }

            if (converted != original && result == null) {
                result = new StringBuilder(input.length());
                result.append(input, 0, i);
            }
            if (result != null) {
                result.append(converted);
            }
        }

        return result == null ? input : result.toString();
    }
}

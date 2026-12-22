package dev.akram.westerndigits;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DigitConverterTest {
    @Test
    void convertsArabicIndicDigits() {
        assertEquals("162 827 9", DigitConverter.toAsciiDigits("١٦٢ ٨٢٧ ٩"));
    }

    @Test
    void convertsPersianDigits() {
        assertEquals("162 827 9", DigitConverter.toAsciiDigits("۱۶۲ ۸۲۷ ۹"));
    }

    @Test
    void preservesOtherCharacters() {
        assertEquals("/fill 162 827 9 minecraft:stone",
                DigitConverter.toAsciiDigits("/fill ١٦٢ ٨٢٧ ٩ minecraft:stone"));
    }

    @Test
    void leavesAsciiAndNullUntouched() {
        assertEquals("/fill 162 827 9", DigitConverter.toAsciiDigits("/fill 162 827 9"));
        assertEquals(null, DigitConverter.toAsciiDigits(null));
    }
}

package org.example;

import org.junit.jupiter.api.Test;
import static org.example.ReverseLetter.reverseLetter;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ReverseLetterTest {
    @Test
    public void reverseLetter_shouldReverseLetters_ifInputContainsMixedCharacters() {
        String result = reverseLetter("J@va the be$t!123");
        assertEquals("t@eb eht av$J!123", result);
    }

    @Test
    public void reverseLetter_shouldReturnEmptyString_ifInputIsBlank() {
        String result = reverseLetter("");
        assertEquals("", result);
    }

    @Test
    public void reverseLetter_shouldReturnOriginalString_ifInputContainsOneCharacter() {
        String result = reverseLetter("a");
        assertEquals("a", result);
    }

    @Test
    public void reverseLetter_shouldReturnOriginalString_ifInputContainsNoLetters() {
        String result = reverseLetter("123 !@#");
        assertEquals("123 !@#", result);
    }

    @Test
    public void reverseLetter_shouldReturnOriginalString_ifInputContainsOnlyLetters() {
        String result = reverseLetter("abcd");
        assertEquals("dcba", result);
    }

    @Test
    public void reverseLetter_shouldReverseLettersAndPreserveNonLetters_ifNonLettersAreAtBeginningMiddleAndEnd() {
        String result = reverseLetter("%1qwe45rty&2");
        assertEquals("%1ytr45ewq&2", result);
    }

    @Test
    public void reverseLetter_shouldPreserveLetterCase_ifReversingLetters() {
        String result = reverseLetter("AbCdEf");
        assertEquals("fEdCbA", result);
    }

    @Test
    public void reverseLetter_shouldThrowIllegalArgumentException_ifInputIsNull() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            reverseLetter(null);
        });
        assertEquals("Строка не должна быть null!", exception.getMessage());
    }
}

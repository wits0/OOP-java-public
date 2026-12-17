package ru.nsu.wits.Task151.elements.inline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/** Проверки обычного текста и inline-форматирования. */
class TextTest {

    /** Проверяет сериализацию всех поддерживаемых вариантов текста. */
    @Test
    void serializesPlainAndFormattedText() {
        assertEquals("plain", new Text("plain").serialize());
        assertEquals("**bold**", new Text.Bold("bold").serialize());
        assertEquals("*italic*", new Text.Italic("italic").serialize());
        assertEquals("~~old~~", new Text.Strikethrough("old").serialize());
        assertEquals("`code`", new Text.InlineCode("code").serialize());
    }

    /** Проверяет, что null нельзя передать в обычный и форматированный текст. */
    @Test
    void rejectsNullText() {
        assertThrows(IllegalArgumentException.class, () -> new Text(null));
        assertThrows(IllegalArgumentException.class, () -> new Text.Bold(null));
        assertThrows(IllegalArgumentException.class, () -> new Text.Italic(null));
        assertThrows(IllegalArgumentException.class, () -> new Text.Strikethrough(null));
        assertThrows(IllegalArgumentException.class, () -> new Text.InlineCode(null));
    }
}

package ru.nsu.wits.Task151.elements.block;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import ru.nsu.wits.Task151.elements.inline.Text;

/** Проверки цитат и их Builder. */
class QuoteTest {

    /** Проверяет обычную, многострочную и пустую цитату. */
    @Test
    void serializesQuotes() {
        assertEquals("> text", new Quote("text").serialize());
        assertEquals("> first\n> second", new Quote("first\nsecond").serialize());
        assertEquals("> first\n> ", new Quote("first\n").serialize());
        assertEquals("> ", new Quote("").serialize());
        assertEquals("> **bold**", new Quote(new Text.Bold("bold")).serialize());
    }

    /** Проверяет Builder и обязательность содержимого цитаты. */
    @Test
    void builderCreatesQuote() {
        assertEquals("> text", new Quote.Builder().withText("text").build().serialize());
        assertEquals("> *text*", new Quote.Builder()
                .withContent(new Text.Italic("text"))
                .build()
                .serialize());
        assertThrows(IllegalStateException.class, () -> new Quote.Builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> new Quote.Builder().withText(null));
        assertThrows(IllegalArgumentException.class,
                () -> new Quote((ru.nsu.wits.Task151.elements.Element) null));
    }
}

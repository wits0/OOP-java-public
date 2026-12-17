package ru.nsu.wits.Task151.elements.inline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/** Проверки Markdown-ссылок. */
class LinkTest {

    /** Проверяет ссылки с обычной и форматированной подписью. */
    @Test
    void serializesLinks() {
        assertEquals("[Google](https://google.com)",
                new Link("Google", "https://google.com").serialize());
        assertEquals("[**OpenAI**](https://openai.com)",
                new Link(new Text.Bold("OpenAI"), "https://openai.com").serialize());
    }

    /** Проверяет обработку отсутствующего текста и адреса. */
    @Test
    void rejectsMissingLabelOrUrl() {
        assertThrows(IllegalArgumentException.class, () -> new Link((String) null, "https://site.test"));
        assertThrows(IllegalArgumentException.class, () -> new Link("text", null));
        assertThrows(IllegalArgumentException.class, () -> new Link("text", "  "));
        assertThrows(IllegalArgumentException.class,
                () -> new Link((ru.nsu.wits.Task151.elements.Element) null, "https://site.test"));
    }
}

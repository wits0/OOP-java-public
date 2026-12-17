package ru.nsu.wits.Task151.elements.inline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/** Проверки Markdown-изображений. */
class ImageTest {

    /** Проверяет формирование Markdown-изображения. */
    @Test
    void serializesImage() {
        assertEquals("![Cat](cat.png)", new Image("Cat", "cat.png").serialize());
    }

    /** Проверяет недопустимые значения описания и адреса. */
    @Test
    void rejectsMissingDescriptionOrUrl() {
        assertThrows(IllegalArgumentException.class, () -> new Image(null, "cat.png"));
        assertThrows(IllegalArgumentException.class, () -> new Image("Cat", null));
        assertThrows(IllegalArgumentException.class, () -> new Image("Cat", "  "));
    }
}

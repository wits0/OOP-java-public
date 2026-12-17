package ru.nsu.wits.Task151.elements.block;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/** Проверки блоков кода и их Builder. */
class CodeBlockTest {

    /** Проверяет блоки с языком, без языка и с уже существующим переводом строки. */
    @Test
    void serializesCodeBlocks() {
        assertEquals("```\ncode\n```", new CodeBlock("code").serialize());
        assertEquals("```java\ncode\n```", new CodeBlock("code", "java").serialize());
        assertEquals("```java\ncode\n```", new CodeBlock("code\n", "java").serialize());
    }

    /** Проверяет обязательные параметры конструктора. */
    @Test
    void rejectsNullArguments() {
        assertThrows(IllegalArgumentException.class, () -> new CodeBlock(null));
        assertThrows(IllegalArgumentException.class, () -> new CodeBlock(null, "java"));
        assertThrows(IllegalArgumentException.class, () -> new CodeBlock("code", null));
    }

    /** Проверяет Builder и его ошибочные состояния. */
    @Test
    void builderCreatesCodeBlock() {
        assertEquals("```\ncode\n```", new CodeBlock.Builder().withCode("code").build().serialize());
        assertEquals("```java\ncode\n```", new CodeBlock.Builder()
                .withCode("code")
                .withLanguage("java")
                .build()
                .serialize());
        assertThrows(IllegalStateException.class, () -> new CodeBlock.Builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> new CodeBlock.Builder().withCode("code").withLanguage(null).build());
    }
}

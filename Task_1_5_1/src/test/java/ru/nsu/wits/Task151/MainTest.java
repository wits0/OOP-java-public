package ru.nsu.wits.Task151;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

/** Проверки точки входа и демонстрационного документа. */
class MainTest {

    /** Проверяет, что пример содержит все добавленные основные элементы. */
    @Test
    void createExampleContainsMarkdownElements() {
        String result = Main.createExample();

        assertTrue(result.startsWith("# Пример Markdown"));
        assertTrue(result.contains("- Первый пункт"));
        assertTrue(result.contains("| Index"));
        assertTrue(result.contains("```java"));
    }

    /** Проверяет доступность конструктора только внутри пакета. */
    @Test
    void utilityConstructorIsPackagePrivate() throws Exception {
        Main instance = new Main();
        assertNotNull(instance);
    }

    /** Проверяет вывод примера через стандартную точку входа. */
    @Test
    void mainPrintsExample() {
        PrintStream previousOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8.name()));
            Main.main(null);
        } catch (java.io.UnsupportedEncodingException exception) {
            throw new IllegalStateException(exception);
        } finally {
            System.setOut(previousOut);
        }

        assertEquals(Main.createExample() + System.lineSeparator(),
                new String(output.toByteArray(), StandardCharsets.UTF_8));
    }
}

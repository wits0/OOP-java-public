package ru.nsu.wits.Task151;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import ru.nsu.wits.Task151.elements.Element;
import ru.nsu.wits.Task151.elements.block.CodeBlock;
import ru.nsu.wits.Task151.elements.block.Heading;
import ru.nsu.wits.Task151.elements.block.MarkdownList;
import ru.nsu.wits.Task151.elements.block.Table;
import ru.nsu.wits.Task151.elements.inline.Text;

/**
 * Точка входа и простой пример использования Markdown-библиотеки.
 *
 * <p>Класс собирает несколько элементов Markdown и выводит результат в консоль.
 */
public final class Main {

    /** Создаёт экземпляр Main; конструктор доступен только внутри пакета. */
    Main() {
    }

    /**
     * Запускает пример библиотеки и печатает Markdown-документ.
     *
     * @param args аргументы командной строки; в примере не используются
     */
    public static void main(String[] args) {
        System.out.println(createExample());
    }

    /**
     * Создаёт демонстрационный Markdown-документ.
     *
     * @return готовый Markdown-документ
     */
    public static String createExample() {
        MarkdownList list = new MarkdownList.Builder()
                .unordered()
                .addItem("Первый пункт")
                .addItem("Второй пункт")
                .build();

        Table table = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT)
                .withRowLimit(8)
                .addRow("Index", "Value")
                .addRow(1, 8)
                .addRow(2, 3)
                .build();

        List<Element> elements = new ArrayList<Element>();
        elements.add(new Heading(1, "Пример Markdown"));
        elements.add(new Text("Список:"));
        elements.add(list);
        elements.add(new Text("Таблица:"));
        elements.add(table);
        elements.add(new CodeBlock("System.out.println(\"Hello\");", "java"));

        return elements.stream()
                .map(Element::serialize)
                .collect(Collectors.joining("\n\n"));
    }
}

package Bai4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

interface Sorter {
    int[] sort(int[] arr);
}

class LegacySorter {
    public int[] quickSort(int[] arr) {
        Arrays.sort(arr);
        return arr;
    }
}

class SorterAdapter implements Sorter {
    private LegacySorter legacySorter = new LegacySorter();

    @Override
    public int[] sort(int[] arr) {
        return legacySorter.quickSort(arr);
    }
}

class ReportTemplate implements Cloneable {
    private String title;
    private String footer;
    private List<String> sections;

    public ReportTemplate(String title, String footer, List<String> sections) {
        this.title = title;
        this.footer = footer;
        this.sections = new ArrayList<>(sections);
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public ReportTemplate clone() {
        return new ReportTemplate(title, footer, sections);
    }

    public void display() {
        System.out.println("Title: " + title);
        System.out.println("Sections: " + sections);
        System.out.println("Footer: " + footer);
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Adapter ===");

        Sorter sorter = new SorterAdapter();
        int[] arr = {5, 3, 8, 1, 2};

        System.out.println(Arrays.toString(sorter.sort(arr)));

        System.out.println("\n=== Prototype ===");

        ReportTemplate original = new ReportTemplate(
                "Original Report",
                "End of Report",
                Arrays.asList("Introduction", "Content", "Conclusion")
        );

        ReportTemplate report1 = original.clone();
        ReportTemplate report2 = original.clone();

        report1.setTitle("Report 1");
        report2.setTitle("Report 2");

        original.display();
        System.out.println();

        report1.display();
        System.out.println();

        report2.display();
    }
}
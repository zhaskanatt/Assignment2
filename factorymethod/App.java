package factorymethod;

public class App {
    public static void main(String[] args) {
        DocumentExporter csv = new CsvExporter();
        DocumentExporter pdf = new PdfExporter();
        String[] rows = {"1|Apple", "2|Banana"};
        csv.export("Fruits", rows);
        pdf.export("Fruits", rows);
    }
}

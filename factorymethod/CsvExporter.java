package factorymethod;

public class CsvExporter extends DocumentExporter {
    @Override
    protected Writer createWriter() {
        return new CsvWriter();
    }
}

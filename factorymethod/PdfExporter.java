package factorymethod;

public class PdfExporter extends DocumentExporter {
    @Override
    protected Writer createWriter() {
        return new PdfWriter();
    }
}

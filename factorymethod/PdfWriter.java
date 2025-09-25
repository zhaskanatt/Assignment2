package factorymethod;

public class PdfWriter implements Writer {
    @Override
    public void write(String content) {
        System.out.println("[PDF] " + content);
    }
}


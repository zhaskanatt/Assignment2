package factorymethod;

public class CsvWriter implements Writer {
    @Override
    public void write(String content) {
        System.out.println("[CSV] " + content.replace('|', ','));
    }
}

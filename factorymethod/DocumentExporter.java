package factorymethod;

public abstract class DocumentExporter {
    protected abstract Writer createWriter();
    public void export(String title, String... rows) {
        Writer writer = createWriter();
        StringBuilder sb = new StringBuilder("Title: ").append(title).append("\n");
        for (String row : rows) sb.append(row).append("\n");
        writer.write(sb.toString());
    }
}

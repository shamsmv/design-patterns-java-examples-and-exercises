// Factory Practice Exercise — starter code. Two services export documents, and each
// one decides for itself how to handle every format. Refactor it so the format
// decision lives in one place (Simple Factory), then remove the switch (Factory Method).
// See README.md in this folder for the full task and requirements.
interface Exporter{
    public void export(String title, String content);
}
abstract class DocumentExport{
    protected abstract Exporter createExporter();

    public void run(String title, String content){
        if(title == null || title.isBlank()){
            throw  new IllegalArgumentException("Title is required");
        }
        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("Content is required");
        }
        System.out.println("Preparing \"" + title + "\"...");

        Exporter exporter = createExporter();

        exporter.export(title, content);

        System.out.println("Done.");
        System.out.println();
    }
}
class PdfExport extends DocumentExport {
    @Override
    protected Exporter createExporter() {
        return new PdfExporter();
    }
}
class CsvExport extends DocumentExport {
    @Override
    protected Exporter createExporter() {
        return new CsvExporter();
    }
}
class JsonExport extends DocumentExport {
    @Override
    protected Exporter createExporter() {
        return new JsonExporter();
    }
}
class XmlExport extends DocumentExport {
    @Override
    protected Exporter createExporter() {
        return new XmlExporter();
    }
}

class PdfExporter implements Exporter{
    @Override
    public void export(String title, String content){
        System.out.println("[PDF] " + title);
        System.out.println("  " + content + " (laid out on A4 pages)");
    }
}
class CsvExporter implements Exporter{
    @Override
    public void export(String title, String content){
        System.out.println("[CSV] " + title);
        System.out.println("  " + content.replace(" ", ","));
    }
}
class JsonExporter implements Exporter{
    @Override
    public void export(String title, String content){
        System.out.println("[JSON] " + title);
        System.out.println("  {\"title\": \"" + title + "\", \"content\": \"" + content + "\"}");
    }
}
class XmlExporter implements Exporter{
    @Override
    public void export(String title, String content){
        System.out.println("[XML] " + title);
        System.out.println("<report title=\"" + title + "\">" + content + "</report>");
    }
}
public class Starter {
    public static void main(String[] args) {

        String title = "Monthly Sales";
        String content = "Product A Product B Product C";

        DocumentExport pdf = new PdfExport();
        DocumentExport csv = new CsvExport();
        DocumentExport json = new JsonExport();
        DocumentExport xml = new XmlExport();

        pdf.run(title, content);
        csv.run(title, content);
        json.run(title, content);
        xml.run(title, content);
    }
}

// Factory Practice Exercise — starter code. Two services export documents, and each
// one decides for itself how to handle every format. Refactor it so the format
// decision lives in one place (Simple Factory), then remove the switch (Factory Method).
// See README.md in this folder for the full task and requirements.
interface Exporter{
    public void export(String title, String content);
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
// Added 1 new class and 1 new case.
// Modified 1 existing class: ExporterFactory.
class XmlExporter implements Exporter{
    @Override
    public void export(String title, String content){
        System.out.println("[XML] " + title);
        System.out.println("<report title=\"" + title + "\">" + content + "</report>");
    }
}
class ExporterFactory{
    public static Exporter createExporter(String format){
        switch (format.toUpperCase()){
            case "PDF" :
                return new PdfExporter();
            case "CSV" :
                return new CsvExporter();
            case "JSON" :
                return new JsonExporter();
            case "XML" :
                return new XmlExporter();
            default:
                throw  new IllegalArgumentException("Unknown export format: " + format);
        }
    }
}
class SalesReportService {
    public void exportReport(String format, String title, String content) {
        Exporter exporter = ExporterFactory.createExporter(format);
        exporter.export(title, content);
    }
}

class InvoiceService {
    public void exportInvoice(String format, String title, String content) {
        Exporter exporter = ExporterFactory.createExporter(format);
        exporter.export(title, content);
    }
}

public class Starter {
    public static void main(String[] args) {

        SalesReportService salesReportService = new SalesReportService();
        salesReportService.exportReport(
                "JSON",
                "Monthly Sales",
                "Product A Product B Product C"
        );

    }
}

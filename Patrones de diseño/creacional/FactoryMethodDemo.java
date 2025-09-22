// Report.java (Producto abstracto)
interface Report {
    String generate(String data);
}

// Productos concretos
class PDFReport implements Report {
    public String generate(String data) {
        return "📄 Generando Reporte en PDF con datos: " + data;
    }
}

class ExcelReport implements Report {
    public String generate(String data) {
        return "📊 Generando Reporte en Excel con datos: " + data;
    }
}

class HTMLReport implements Report {
    public String generate(String data) {
        return "🌐 Generando Reporte en HTML con datos: " + data;
    }
}

// Factory
class ReportFactory {
    public static Report createReport(String type) {
        switch (type) {
            case "PDF": return new PDFReport();
            case "Excel": return new ExcelReport();
            case "HTML": return new HTMLReport();
            default: throw new IllegalArgumentException("Formato no soportado");
        }
    }
}

// Main
public class FactoryMethodDemo {
    public static void main(String[] args) {
        String data = "{ventas:1500, clientes:32}";

        String[] formatos = {"PDF", "Excel", "HTML"};
        for (String formato : formatos) {
            Report reporte = ReportFactory.createReport(formato);
            System.out.println(reporte.generate(data));
        }
    }
}

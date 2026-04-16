public class ProcessedDocument{
    public static void main(String[] args){
        
        // Initializing registry
        DocumentRegistry documentRegistry = new DocumentRegistry();
        Document annualReport2024Pdf = documentRegistry.createPdfDocument();
        Document meetingNotesText = documentRegistry.createTextDocument();
        Document salesDataQ1Spreadsheet = documentRegistry.createSpreadsheet();

        System.out.println();

        // Opening, Getting type of each document (as prototypes)
        annualReport2024Pdf.open();
        System.out.println(annualReport2024Pdf.getType() + "\n");

        meetingNotesText.open();
        System.out.println(meetingNotesText.getType() + "\n");
        
        salesDataQ1Spreadsheet.open();
        System.out.println(salesDataQ1Spreadsheet.getType() + "\n");
        
        // Cloning a PDF and changing the file name
        Document summaryReportPdf = documentRegistry.getPdfPrototype().clone();
        ((PdfDocument) summaryReportPdf).setFileName("summary_report.pdf");
        ((PdfDocument) summaryReportPdf).setPageCount(30);
        summaryReportPdf.open();
    }
}
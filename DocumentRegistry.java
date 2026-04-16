public class DocumentRegistry{
    private PdfDocument pdfPrototype;
    private TextDocument textDocumentPrototype;
    private SpreadsheetDocument spreadsheetPrototype;

    public DocumentRegistry(){
        pdfPrototype = new PdfDocument("annual_report_2024.pdf", "Acme Corp", 150);
        textDocumentPrototype = new TextDocument("meeting_notes.txt", "UTF-8", 250);
        spreadsheetPrototype = new SpreadsheetDocument("sales_data_q1.xlsx", 1000, 20);
    }
    public Document createPdfDocument(){
        return pdfPrototype.clone();
    }

    public Document createTextDocument(){
        return textDocumentPrototype.clone();
    }

    public Document createSpreadsheet(){   
        return spreadsheetPrototype.clone();
    }

    public Document getPdfPrototype(){
        return pdfPrototype;
    }

    public Document getTextDocumentPrototype(){
        return textDocumentPrototype;
    }

    public Document getSpreadsheetPrototype(){
        return spreadsheetPrototype;
    }
}
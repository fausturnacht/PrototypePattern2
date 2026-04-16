public class SpreadsheetDocument implements Document{
    private String spreadsheetName;
    private int rowCount;
    private int columnCount;

    public SpreadsheetDocument(String spreadsheetName, int rowCount, int columnCount){
        System.out.println("Creating a Spreadsheet Document Prototype.");
        this.spreadsheetName = spreadsheetName;
        this.rowCount = rowCount;
        this.columnCount = columnCount;
    }

    public SpreadsheetDocument(SpreadsheetDocument document){
        this.spreadsheetName = document.spreadsheetName;
        this.rowCount = document.rowCount;
        this.columnCount = document.columnCount;
    }

    @Override
    public Document clone(){
        return new SpreadsheetDocument(this);
    }

    @Override
    public void open(){
        System.out.println("Opening Spreadsheet Document: " + spreadsheetName + " (" + rowCount + " rows, " + columnCount + " columns)");
    }

    @Override
    public String getType(){
        return "Type: Spreadsheet, Name: " + spreadsheetName + ", Rows: " + rowCount + ", Columns: " + columnCount;
    }

    public String getSpreadsheetName(){
        return spreadsheetName;
    }

    public int getRowCount(){
        return rowCount;
    }

    public int getColumnCount(){
        return columnCount;
    }

    public void setSpreadsheetName(String spreadsheetName){
        this.spreadsheetName = spreadsheetName;
    }

    public void setRowCount(int rowCount){
        this.rowCount = rowCount;
    }

    public void setColumnCount(int columnCount){
        this.columnCount = columnCount;
    }
}

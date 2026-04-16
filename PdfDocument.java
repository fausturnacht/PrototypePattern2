public class PdfDocument implements Document{
    private String fileName;
    private String author;
    private int pageCount;

    public PdfDocument(String fileName, String author, int pageCount){
        System.out.println("Creating a PDF Document Prototype.");
        this.fileName = fileName;
        this.author = author;
        this.pageCount = pageCount;
    }

    public PdfDocument(PdfDocument document){
        this.fileName = document.fileName;
        this.author = document.author;
        this.pageCount = document.pageCount;
    }

    @Override
    public Document clone(){
        return new PdfDocument(this);
    }

    @Override
    public void open(){
        System.out.println("Opening PDF Document: " + fileName + " by " + author + " (" + pageCount + " pages)");
    }

    @Override
    public String getType(){
        return "Type: PDF, File: " + fileName + ", Author: " + author + ", Pages: " + pageCount;
    }

    public String getFileName(){
        return fileName;
    }

    public String getAuthor(){
        return author;
    }

    public int getPageCount(){
        return pageCount;
    }

    public void setFileName(String fileName){
        this.fileName = fileName;
    }

    public void setAuthor(String author){
        this.author = author;
    }

    public void setPageCount(int pageCount){
        this.pageCount = pageCount;
    }
}

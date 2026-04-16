public class TextDocument implements Document{
    private String filePath;
    private String encoding;
    private int wordCount;

    public TextDocument(String filePath, String encoding, int wordCount){
        System.out.println("Creating a Text Document Prototype.");
        this.filePath = filePath;
        this.encoding = encoding;
        this.wordCount = wordCount;
    }

    public TextDocument(TextDocument document){
        this.filePath = document.filePath;
        this.encoding = document.encoding;
        this.wordCount = document.wordCount;
    }
    
    @Override
    public Document clone(){
        return new TextDocument(this);
    }

    @Override
    public void open(){
        System.out.println("Opening Text Document: " + filePath + " with encoding: " + encoding + " (" + wordCount + " words)");
    }

    @Override
    public String getType(){
        return "Type: Text, Path: " + filePath + ", Encoding: " + encoding + ", Words: " + wordCount;

    }

    public String getFilePath(){
        return filePath;
    }

    public String getEncoding(){
        return encoding;
    }

    public int getWordCount(){
        return wordCount;
    }

    public void setFilePath(String filePath){
        this.filePath = filePath;
    }

    public void setEncoding(String encoding){
        this.encoding = encoding;
    }

    public void setWordCount(int wordCount){
        this.wordCount = wordCount;
    }
}

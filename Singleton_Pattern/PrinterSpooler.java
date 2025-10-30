package Singleton_Pattern;

public class PrinterSpooler {
    private static PrinterSpooler printerSpooler = new PrinterSpooler();
    private PrinterSpooler(){
        System.out.println("Print Spooler waiting!!!");
    }
    private static PrinterSpooler getPrinterSpooler(){
        return printerSpooler;
    }
    
    public void showDetails(String fileName){
        System.out.println("File Name: " + fileName);
    }
    public static void main(String[] args) {
        PrinterSpooler printerSpooler = PrinterSpooler.getPrinterSpooler();
        printerSpooler.showDetails("Web-application");
        printerSpooler.showDetails("Figma-portfolio");
    }
}

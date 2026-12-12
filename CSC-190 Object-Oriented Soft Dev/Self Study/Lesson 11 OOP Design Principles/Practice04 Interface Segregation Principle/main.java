// Creation Date: December 11, 2026. at 6:49 PM
// Last Modified: December 11, 2026. at  7:09 PM

import Interfaces.Faxable;
import Interfaces.Printable;
import Interfaces.Scannable;
import Printers.AllInOnePrinter;
import Printers.BasicPrinter;
import Printers.PhotoScanner;

public class main {
    // =========================== CLASS VARIABLES =========================== \\

    // =========================== MAIN =========================== \\
    public static void main(String[] args) {
        // ===[OBJECTS]=== \\
        AllInOnePrinter A01 = new AllInOnePrinter();
        BasicPrinter B01 = new BasicPrinter();
        PhotoScanner P01 = new PhotoScanner();

        // ===[METHODS]=== \\
        sendToPrint(B01, "Report.pdf");
        sendToPrint(A01, "Report.pdf");
        sendToScan(A01, "Contract.pdf");
        sendToFax(A01, "Contract.pdf");
        sendToScan(P01, "Photo.png");
    }

    // =========================== METHODS =========================== \\
    static void sendToPrint(Printable p, String document) {
        p.print(document);
    }
    static void sendToScan(Scannable s, String document) {
        s.scan(document);
    }
    static void sendToFax(Faxable f, String document) {
        f.fax(document);
    }
}

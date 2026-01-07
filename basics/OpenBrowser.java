package basics;

// import java.net.URL;
// import java.util.Scanner;
// public class JavaNet{
//     public static void main (String[] args) throws Exception {
//         URL url = new URL("https://www.google.com");
//         Scanner sc = new Scanner (url.openStream());
//         while (sc.hasNext()){
//             System.out.println(sc.nextLine());
//         }
//         sc.close();
//     }
// }


import java.awt.Desktop;
import java.net.URI;

public class OpenBrowser {
    public static void main(String[] args) throws Exception {
        if (Desktop.isDesktopSupported()) {
            Desktop.getDesktop().browse(new URI("https://www.google.com"));
        } else {
            System.out.println("Desktop not supported. Cannot open browser.");
        }
    }
}

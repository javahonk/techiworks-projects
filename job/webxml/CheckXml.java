import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import org.xml.sax.SAXParseException;

public class CheckXml {
    public static void main(String[] args) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        for (String name : args) {
            try {
                factory.newDocumentBuilder().parse(new File(name));
                System.out.println(name + ": well formed");
            } catch (SAXParseException e) {
                System.out.println(name + ", line " + e.getLineNumber() + ", column "
                        + e.getColumnNumber() + ": " + e.getMessage());
            }
        }
    }
}

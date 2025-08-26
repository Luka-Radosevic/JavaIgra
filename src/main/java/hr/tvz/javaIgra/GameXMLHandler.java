package hr.tvz.javaIgra;

import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class GameXMLHandler {

    private List<String> gameMoves;

    public GameXMLHandler() {
        this.gameMoves = new ArrayList<>();
    }

    public void addMove(String move) {
        gameMoves.add(move);
    }

    public void saveToXML(String filePath, String player, String opponent) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();

            Element root = doc.createElement("Game");
            doc.appendChild(root);

            Element playerElement = doc.createElement("Player");
            playerElement.appendChild(doc.createTextNode(player));
            root.appendChild(playerElement);

            Element opponentElement = doc.createElement("Opponent");
            opponentElement.appendChild(doc.createTextNode(opponent));
            root.appendChild(opponentElement);

            for (String move : gameMoves) {
                Element moveElement = doc.createElement("Move");
                moveElement.appendChild(doc.createTextNode(move));
                root.appendChild(moveElement);
            }

            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File(filePath));

            transformer.transform(source, result);
            System.out.println("Igra spremljena u XML: " + filePath);
        } catch (Exception e) {
            System.err.println("Greška pri spremanju XML-a: " + e.getMessage());
        }
    }
}

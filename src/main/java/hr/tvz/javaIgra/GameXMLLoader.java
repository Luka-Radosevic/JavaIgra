package hr.tvz.javaIgra;

import org.xml.sax.*;
import org.xml.sax.helpers.DefaultHandler;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class GameXMLLoader {

    private List<String> loadedMoves;
    private String player, opponent;

    public GameXMLLoader() {
        this.loadedMoves = new ArrayList<>();
    }

    public void loadFromXML(String filePath) {
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser saxParser = factory.newSAXParser();

            DefaultHandler handler = new DefaultHandler() {
                boolean isMove = false;
                boolean isPlayer = false;
                boolean isOpponent = false;

                @Override
                public void startElement(String uri, String localName, String qName, Attributes attributes) {
                    if (qName.equalsIgnoreCase("Move")) {
                        isMove = true;
                    } else if (qName.equalsIgnoreCase("Player")) {
                        isPlayer = true;
                    } else if (qName.equalsIgnoreCase("Opponent")) {
                        isOpponent = true;
                    }
                }

                @Override
                public void characters(char[] ch, int start, int length) {
                    String value = new String(ch, start, length).trim();

                    if (isMove) {
                        loadedMoves.add(value);
                        isMove = false;
                    } else if (isPlayer) {
                        player = value;
                        isPlayer = false;
                    } else if (isOpponent) {
                        opponent = value;
                        isOpponent = false;
                    }
                }
            };

            saxParser.parse(new File(filePath), handler);
        } catch (Exception e) {
            System.err.println("Greška pri učitavanju XML-a: " + e.getMessage());
        }
    }

    public List<String> getLoadedMoves() {
        return loadedMoves;
    }

    public String getPlayer() {
        return player;
    }

    public String getOpponent() {
        return opponent;
    }
}

package cafe.branden.pinlist.services.commands;

import org.junit.jupiter.api.Test;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import tools.jackson.dataformat.xml.XmlMapper;

public class AddTablesTests {
    @Test
    void encodeXML() {
        String expected = "<AddTables listID=\"100\"><tables name=\"Test\" year=\"1994\" manufacturer=\"Williams\"><notes>Some additional notes</notes></tables></AddTables>";

        AddTables input = new AddTables(
                100L,
                List.of(
                        new PinballTableDescription(
                                "Test",
                                (short)1994,
                                "Williams",
                                "Some additional notes"
                        )
                )
        );

        XmlMapper mapper = new XmlMapper();

        String result = mapper.writeValueAsString(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void decodeXML() {
        String input = "<AddTables listID=\"100\"><tables name=\"Test\" year=\"1994\" manufacturer=\"Williams\"><notes>Some additional notes</notes></tables></AddTables>";
        AddTables expected = new AddTables(
                100L,
                List.of(
                        new PinballTableDescription(
                                "Test",
                                (short)1994,
                                "Williams",
                                "Some additional notes"
                        )
                )
        );

        XmlMapper mapper = new XmlMapper();

        AddTables result = mapper.readValue(input, AddTables.class);

        Assertions.assertEquals(expected, result);
    }
}

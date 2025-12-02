package cafe.branden.pinlist.services.commands;

import tools.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import tools.jackson.dataformat.xml.annotation.JacksonXmlProperty;

import java.util.List;

public record AddTables(
        @JacksonXmlProperty(isAttribute = true)
        long listID,
        @JacksonXmlElementWrapper(useWrapping = false)
        List<PinballTableDescription> tables
) {
}

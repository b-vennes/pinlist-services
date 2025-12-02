package cafe.branden.pinlist.services.commands;

import tools.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import tools.jackson.dataformat.xml.annotation.JacksonXmlText;

public record PinballTableDescription(
        @JacksonXmlProperty(isAttribute = true)
        String name,
        @JacksonXmlProperty(isAttribute = true)
        short year,
        @JacksonXmlProperty(isAttribute = true)
        String manufacturer,
        String notes
) {
}

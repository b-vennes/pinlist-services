package cafe.branden.pinlist.services.commands;

import tools.jackson.dataformat.xml.annotation.JacksonXmlProperty;

public record CreateList(
        @JacksonXmlProperty(isAttribute = true)
        String name
) {
}

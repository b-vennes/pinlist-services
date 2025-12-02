package cafe.branden.pinlist.services.commands;

import tools.jackson.dataformat.xml.annotation.JacksonXmlProperty;

public record CreateListResponse(
        @JacksonXmlProperty(isAttribute = true)
        long id
) {
}

package cafe.branden.pinlist.services.commands;

import tools.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;

import java.util.List;

public record AddTablesResponse(
        @JacksonXmlElementWrapper(useWrapping = false)
        List<Long> ids
) {
}

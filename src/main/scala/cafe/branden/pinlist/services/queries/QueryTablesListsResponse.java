package cafe.branden.pinlist.services.queries;

import tools.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;

import java.util.List;

public record QueryTablesListsResponse(
        @JacksonXmlElementWrapper(useWrapping = false)
        List<PinballTablesListView> lists
) {
}

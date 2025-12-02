package cafe.branden.pinlist.services.queries;

import cafe.branden.pinlist.services.datamodels.PinballTablesListEntity;
import tools.jackson.dataformat.xml.annotation.JacksonXmlProperty;

public record PinballTablesListView(
        @JacksonXmlProperty(isAttribute = true)
        long id,
        @JacksonXmlProperty(isAttribute = true)
        String name,
        @JacksonXmlProperty(isAttribute = true)
        int tablesCount
) {
    public static PinballTablesListView fromDataEntity(PinballTablesListEntity entity) {
        return new PinballTablesListView(
                entity.id(),
                entity.name(),
                entity.tables().size()
        );
    }
}

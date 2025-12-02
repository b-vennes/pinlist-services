package cafe.branden.pinlist.services.queries;

import cafe.branden.pinlist.services.datamodels.PinballTableEntity;
import tools.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import tools.jackson.dataformat.xml.annotation.JacksonXmlText;

public record PinballTableView(
        @JacksonXmlProperty(isAttribute = true)
        long id,
        @JacksonXmlProperty(isAttribute = true)
        String name,
        @JacksonXmlProperty(isAttribute = true)
        short year,
        @JacksonXmlProperty(isAttribute = true)
        String manufacturer,
        String description) {
    public static PinballTableView fromDataEntity(PinballTableEntity entity) {
        return new PinballTableView(
                entity.id(),
                entity.name(),
                entity.year(),
                entity.manufacturer(),
                entity.notes()
        );
    }
}

package cafe.branden.pinlist.services.datamodels;

import jakarta.persistence.*;

import java.util.Objects;
import java.util.Optional;

@Entity
public final class PinballTableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long ID;

    @ManyToOne
    private PinballTablesListEntity list;

    private String name;

    private short year;

    private String manufacturer;

    private String notes;

    public PinballTableEntity() {
       this.ID = 0L;
       this.list = null;
       this.name = "";
       this.year = 0;
       this.manufacturer = "";
       this.notes = "";
    }

    public PinballTableEntity(
            long ID,
            PinballTablesListEntity list,
            String name,
            short year,
            String manufacturer,
            String notes
    ) {
        this.ID = ID;
        this.list = list;
        this.name = name;
        this.year = year;
        this.manufacturer = manufacturer;
        this.notes = notes;
    }

    public PinballTableEntity(
            long listID,
            String name,
            short year,
            String manufacturer,
            String notes
    ) {
       this.ID = 0L;
       this.list = new PinballTablesListEntity(listID);
       this.name = name;
       this.year = year;
       this.manufacturer = manufacturer;
       this.notes = notes;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public long id() {
        return ID;
    }

    public Optional<PinballTablesListEntity> list() {
        return Optional.ofNullable(list);
    }

    public String name() {
        return name;
    }

    public short year() {
        return year;
    }

    public String manufacturer() {
        return manufacturer;
    }

    public String notes() {
        return notes;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (PinballTableEntity) obj;
        return this.ID == that.ID &&
                Objects.equals(this.list, that.list) &&
                Objects.equals(this.name, that.name) &&
                this.year == that.year &&
                Objects.equals(this.manufacturer, that.manufacturer) &&
                Objects.equals(this.notes, that.notes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ID, list, name, year, manufacturer, notes);
    }

    @Override
    public String toString() {
        return "PinballTableEntity[" +
                "id=" + ID + ", " +
                "list=" + list + ", " +
                "name=" + name + ", " +
                "year=" + year + ", " +
                "manufacturer=" + manufacturer + ", " +
                "notes=" + notes + ']';
    }

}

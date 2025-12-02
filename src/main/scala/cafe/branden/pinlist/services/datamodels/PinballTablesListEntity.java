package cafe.branden.pinlist.services.datamodels;

import jakarta.persistence.*;

import java.util.List;
import java.util.Objects;

@Entity
public final class PinballTablesListEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long ID;
    private String name;
    private String owner;

    @OneToMany
    private List<PinballTableEntity> tables;

    public PinballTablesListEntity() {
        this.ID = 0;
        this.name = "";
        this.owner = "";
        this.tables = List.of();
    }

    public PinballTablesListEntity(long ID) {
        this.ID = ID;
        this.name = "";
        this.owner = "";
        this.tables = List.of();
    }

    public PinballTablesListEntity(
            long ID,
            String name,
            String owner,
            List<PinballTableEntity> tables
    ) {
        this.ID = ID;
        this.name = name;
        this.owner = owner;
        this.tables = tables;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public long id() {
        return ID;
    }

    public String name() {
        return name;
    }

    public String owner() {
        return owner;
    }

    public List<PinballTableEntity> tables() {
        return tables;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (PinballTablesListEntity) obj;
        return this.ID == that.ID &&
                Objects.equals(this.name, that.name) &&
                Objects.equals(this.owner, that.owner) &&
                Objects.equals(this.tables, that.tables);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ID, name, owner);
    }

    @Override
    public String toString() {
        return "PinballTablesListEntity[" +
                "id=" + ID + ", " +
                "name=" + name + ", " +
                "owner=" + owner +
                "tables=" + tables + ']';
    }

}

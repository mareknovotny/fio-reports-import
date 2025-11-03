package cz.fio.ibschema;

import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlValue;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class ColumnLong {
    @XmlValue
    private Long value;

    @XmlAttribute(name = "name", required = true)
    private String name;

    @XmlAttribute(name = "id", required = true)
    private Long id;

    public ColumnLong() {}

    public Long getValue() { return value; }
    public void setValue(Long value) { this.value = value; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
}

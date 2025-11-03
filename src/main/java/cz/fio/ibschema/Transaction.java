package cz.fio.ibschema;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class Transaction {
    @XmlElement(name = "column_22", required = true)
    private ColumnString column22;

    @XmlElement(name = "column_0", required = true)
    private ColumnDate column0;

    @XmlElement(name = "column_1", required = true)
    private ColumnDecimal column1;

    @XmlElement(name = "column_14", required = true)
    private ColumnString column14;

    // optional columns
    @XmlElement(name = "column_2")
    private ColumnString column2;

    @XmlElement(name = "column_10")
    private ColumnString column10;

    @XmlElement(name = "column_3")
    private ColumnString column3;

    @XmlElement(name = "column_12")
    private ColumnString column12;

    @XmlElement(name = "column_4")
    private ColumnString column4;

    @XmlElement(name = "column_5")
    private ColumnString column5;

    @XmlElement(name = "column_6")
    private ColumnString column6;

    @XmlElement(name = "column_7")
    private ColumnString column7;

    @XmlElement(name = "column_16")
    private ColumnString column16;

    @XmlElement(name = "column_8")
    private ColumnString column8;

    @XmlElement(name = "column_9")
    private ColumnString column9;

    @XmlElement(name = "column_18")
    private ColumnString column18;

    @XmlElement(name = "column_25")
    private ColumnString column25;

    @XmlElement(name = "column_26")
    private ColumnString column26;

    @XmlElement(name = "column_17")
    private ColumnLong column17;

    @XmlElement(name = "column_27")
    private ColumnString column27;

    public Transaction() {}

    // Getters & setters (a subset; add more as needed)
    public ColumnString getColumn22() { return column22; }
    public void setColumn22(ColumnString column22) { this.column22 = column22; }

    public ColumnDate getColumn0() { return column0; }
    public void setColumn0(ColumnDate column0) { this.column0 = column0; }

    public ColumnDecimal getColumn1() { return column1; }
    public void setColumn1(ColumnDecimal column1) { this.column1 = column1; }

    public ColumnString getColumn14() { return column14; }
    public void setColumn14(ColumnString column14) { this.column14 = column14; }

    public ColumnLong getColumn17() { return column17; }
    public void setColumn17(ColumnLong column17) { this.column17 = column17; }
}

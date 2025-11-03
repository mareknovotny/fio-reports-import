// Jakarta-adapted copy of generated PosType (imports converted from javax -> jakarta)
package cz.fio.ibschema.jaxb;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for pos_type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="pos_type"&gt;
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *     &lt;enumeration value="ON_US"/&gt;
 *     &lt;enumeration value="DOMESTIC"/&gt;
 *     &lt;enumeration value="FOREIGN"/&gt;
 *   &lt;/restriction&gt;
 * &lt;/simpleType&gt;
 * </pre>
 * 
 */
@XmlType(name = "pos_type", namespace = "")
@XmlEnum
public enum PosType {

    ON_US,
    DOMESTIC,
    FOREIGN;

    public String value() {
        return name();
    }

    public static PosType fromValue(String v) {
        return valueOf(v);
    }

}

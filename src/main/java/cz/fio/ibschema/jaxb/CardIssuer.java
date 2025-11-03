// Jakarta-adapted copy of generated CardIssuer (imports converted from javax -> jakarta)
package cz.fio.ibschema.jaxb;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for card_issuer.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="card_issuer"&gt;
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *     &lt;enumeration value="MASTERCARD"/&gt;
 *     &lt;enumeration value="VISA"/&gt;
 *   &lt;/restriction&gt;
 * &lt;/simpleType&gt;
 * </pre>
 * 
 */
@XmlType(name = "card_issuer", namespace = "")
@XmlEnum
public enum CardIssuer {

    MASTERCARD,
    VISA;

    public String value() {
        return name();
    }

    public static CardIssuer fromValue(String v) {
        return valueOf(v);
    }

}

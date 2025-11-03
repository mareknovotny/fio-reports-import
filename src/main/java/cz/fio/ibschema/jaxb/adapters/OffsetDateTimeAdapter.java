package cz.fio.ibschema.jaxb.adapters;

import jakarta.xml.bind.annotation.adapters.XmlAdapter;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeParseException;

/** Adapter between xs:dateTime string and java.time.OffsetDateTime.
 *  If the input lacks an offset, it will be treated as local date-time and converted to UTC.
 */
public class OffsetDateTimeAdapter extends XmlAdapter<String, OffsetDateTime> {

    @Override
    public OffsetDateTime unmarshal(String v) throws Exception {
        if (v == null || v.isEmpty()) return null;
        try {
            return OffsetDateTime.parse(v);
        } catch (DateTimeParseException ex) {
            // fallback to LocalDateTime and assume UTC
            LocalDateTime ldt = LocalDateTime.parse(v);
            return ldt.atOffset(ZoneOffset.UTC);
        }
    }

    @Override
    public String marshal(OffsetDateTime v) throws Exception {
        if (v == null) return null;
        return v.toString();
    }
}

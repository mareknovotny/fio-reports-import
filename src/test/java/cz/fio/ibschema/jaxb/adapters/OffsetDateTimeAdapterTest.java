package cz.fio.ibschema.jaxb.adapters;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.*;

public class OffsetDateTimeAdapterTest {

    private final OffsetDateTimeAdapter adapter = new OffsetDateTimeAdapter();

    @Test
    public void unmarshalWithOffset() throws Exception {
        OffsetDateTime odt = adapter.unmarshal("2025-11-03T10:15:30+02:00");
        assertEquals(OffsetDateTime.of(2025,11,3,10,15,30,0, ZoneOffset.ofHours(2)), odt);
    }

    @Test
    public void unmarshalWithoutOffsetFallsbackToUTC() throws Exception {
        OffsetDateTime odt = adapter.unmarshal("2025-11-03T10:15:30");
        assertEquals(LocalDateTime.of(2025,11,3,10,15,30).atOffset(ZoneOffset.UTC), odt);
    }

    @Test
    public void marshalAndNull() throws Exception {
        OffsetDateTime v = OffsetDateTime.of(2025,11,3,10,15,30,0, ZoneOffset.ofHours(1));
        assertEquals("2025-11-03T10:15:30+01:00", adapter.marshal(v));
        assertNull(adapter.marshal(null));
    }

    @Test
    public void unmarshalInvalidThrows() {
        assertThrows(Exception.class, () -> adapter.unmarshal("not-a-date"));
    }
}

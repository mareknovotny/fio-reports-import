package cz.fio.ibschema.jaxb.adapters;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class LocalDateAdapterTest {

    private final LocalDateAdapter adapter = new LocalDateAdapter();

    @Test
    public void unmarshalNullEmpty() throws Exception {
        assertNull(adapter.unmarshal(null));
        assertNull(adapter.unmarshal(""));
    }

    @Test
    public void unmarshalValid() throws Exception {
        LocalDate d = adapter.unmarshal("2025-11-03");
        assertEquals(LocalDate.of(2025, 11, 3), d);
    }

    @Test
    public void marshal() throws Exception {
        assertEquals("2025-11-03", adapter.marshal(LocalDate.of(2025, 11, 3)));
        assertNull(adapter.marshal(null));
    }
}

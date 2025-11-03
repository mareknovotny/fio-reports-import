package cz.fio.ibschema.jaxb;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EnumTests {

    @Test
    public void statusEnum() {
        assertEquals(Status.OK, Status.fromValue("ok"));
        assertEquals("error", Status.ERROR.value());
    }

    @Test
    public void countryTypeEnum() {
        assertEquals(CountryType.CZ, CountryType.fromValue("CZ"));
        assertEquals("CZ", CountryType.CZ.value());
    }

    @Test
    public void cardIssuerEnum() {
        assertEquals(CardIssuer.VISA, CardIssuer.fromValue("VISA"));
    }

    @Test
    public void posTypeEnum() {
        assertEquals(PosType.FOREIGN, PosType.fromValue("FOREIGN"));
    }
}

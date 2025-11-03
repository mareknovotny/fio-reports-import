package cz.fio.ibschema.jaxb;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import org.junit.jupiter.api.Test;

import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.*;

public class MerchantStatementUnmarshalTest {

    @Test
    public void unmarshalMinimalMerchantStatement() throws Exception {
    String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" +
        "<MerchantStatement xmlns=\"http://www.fio.cz/IBSchema\">" +
                "  <Info>" +
                "    <accountId>12345</accountId>" +
                "    <bankId>6789</bankId>" +
                "    <currency>CZK</currency>" +
                "    <iban>CZ6508000000001234567899</iban>" +
                "    <bic>GIBACZPX</bic>" +
                "  </Info>" +
                "</MerchantStatement>";

        JAXBContext ctx = JAXBContext.newInstance(MerchantStatement.class);
        Unmarshaller u = ctx.createUnmarshaller();
        MerchantStatement ms = (MerchantStatement) u.unmarshal(new StringReader(xml));

        assertNotNull(ms);
        assertNotNull(ms.getInfo());
        assertEquals("12345", ms.getInfo().getAccountId());
        assertEquals("6789", ms.getInfo().getBankId());
        assertEquals("CZK", ms.getInfo().getCurrency());
        assertEquals("CZ6508000000001234567899", ms.getInfo().getIban());
        assertEquals("GIBACZPX", ms.getInfo().getBic());
        assertNull(ms.getTransactionList());
    }
}

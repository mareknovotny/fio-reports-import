package cz.fio.ibschema.jaxb.integration;

import cz.fio.ibschema.jaxb.MerchantStatement;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.*;

public class MerchantStatementIntegrationTest {

    @Test
    public void parseIntegrationSample() throws Exception {
        try (InputStream is = this.getClass().getResourceAsStream("/samples/merchant_integration.xml")) {
            assertNotNull(is, "Sample XML resource not found");

            JAXBContext ctx = JAXBContext.newInstance(MerchantStatement.class);
            Unmarshaller u = ctx.createUnmarshaller();
            MerchantStatement ms = (MerchantStatement) u.unmarshal(is);

            assertNotNull(ms);
            assertNotNull(ms.getInfo());
            assertEquals("int-acc", ms.getInfo().getAccountId());
            assertEquals(LocalDate.of(2025,11,1), ms.getInfo().getDateStart());
            assertEquals(LocalDate.of(2025,11,3), ms.getInfo().getDateEnd());

            assertNotNull(ms.getTransactionList());
            assertEquals(2, ms.getTransactionList().getTransaction().size());

            MerchantStatement.TransactionList.Transaction t1 = ms.getTransactionList().getTransaction().get(0);
            assertEquals("with-offset", t1.getNote());
            assertEquals(OffsetDateTime.of(2025,11,2,12,34,56,0, ZoneOffset.ofHours(2)), t1.getTransactionDateTime());

            MerchantStatement.TransactionList.Transaction t2 = ms.getTransactionList().getTransaction().get(1);
            assertEquals("no-offset", t2.getNote());
            // no-offset parsed and converted to UTC by adapter
            assertEquals(OffsetDateTime.of(2025,11,3,8,0,0,0, ZoneOffset.UTC), t2.getTransactionDateTime());
            assertEquals(LocalDate.of(2025,11,4), t2.getSettlementDate());
        }
    }
}

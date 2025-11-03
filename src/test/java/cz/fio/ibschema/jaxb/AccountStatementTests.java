package cz.fio.ibschema.jaxb;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import org.junit.jupiter.api.Test;

import java.io.StringReader;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class AccountStatementTests {

    @Test
    public void unmarshalMultipleTransactions() throws Exception {
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" +
                "<AccountStatement xmlns=\"http://www.fio.cz/IBSchema\">" +
                "  <Info>" +
                "    <accountId>acc-A</accountId>" +
                "    <bankId>BANKA</bankId>" +
                "    <currency>EUR</currency>" +
                "  </Info>" +
                "  <TransactionList>" +
                "    <Transaction>" +
                "      <column_22 name=\"desc\" id=\"22\">First payment</column_22>" +
                "      <column_0 name=\"date\" id=\"0\">2025-11-03</column_0>" +
                "      <column_1 name=\"amount\" id=\"1\">10.50</column_1>" +
                "      <column_14 name=\"partner\" id=\"14\">Alice</column_14>" +
                "    </Transaction>" +
                "    <Transaction>" +
                "      <column_22 name=\"desc\" id=\"22\">Second payment</column_22>" +
                "      <column_0 name=\"date\" id=\"0\">2025-11-02</column_0>" +
                "      <column_1 name=\"amount\" id=\"1\">20.00</column_1>" +
                "      <column_14 name=\"partner\" id=\"14\">Bob</column_14>" +
                "    </Transaction>" +
                "  </TransactionList>" +
                "</AccountStatement>";

        JAXBContext ctx = JAXBContext.newInstance(AccountStatement.class);
        Unmarshaller u = ctx.createUnmarshaller();
        AccountStatement as = (AccountStatement) u.unmarshal(new StringReader(xml));

        assertNotNull(as);
        assertNotNull(as.getInfo());
        assertEquals("acc-A", as.getInfo().getAccountId());
        assertNotNull(as.getTransactionList());
        assertEquals(2, as.getTransactionList().getTransaction().size());

        AccountStatement.TransactionList.Transaction t1 = as.getTransactionList().getTransaction().get(0);
        assertEquals("First payment", t1.getColumn22().getValue());
        assertEquals(new BigDecimal("10.50"), t1.getColumn1().getValue());
        assertEquals("Alice", t1.getColumn14().getValue());

        AccountStatement.TransactionList.Transaction t2 = as.getTransactionList().getTransaction().get(1);
        assertEquals("Second payment", t2.getColumn22().getValue());
        assertEquals(new BigDecimal("20.00"), t2.getColumn1().getValue());
        assertEquals("Bob", t2.getColumn14().getValue());
    }

    @Test
    public void unmarshalMissingOptionalFields() throws Exception {
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" +
                "<AccountStatement xmlns=\"http://www.fio.cz/IBSchema\">" +
                "  <Info/>" +
                "</AccountStatement>";

        JAXBContext ctx = JAXBContext.newInstance(AccountStatement.class);
        Unmarshaller u = ctx.createUnmarshaller();
        AccountStatement as = (AccountStatement) u.unmarshal(new StringReader(xml));

        assertNotNull(as);
        assertNotNull(as.getInfo());
        // optional fields should be null
        assertNull(as.getInfo().getIban());
        assertNull(as.getTransactionList());
    }
}

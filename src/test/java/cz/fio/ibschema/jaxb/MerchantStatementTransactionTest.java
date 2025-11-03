package cz.fio.ibschema.jaxb;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import org.junit.jupiter.api.Test;

import java.io.StringReader;
import java.io.StringWriter;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class MerchantStatementTransactionTest {

    @Test
    public void unmarshalWithTransaction() throws Exception {
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" +
                "<MerchantStatement xmlns=\"http://www.fio.cz/IBSchema\">" +
                "  <Info>" +
                "    <accountId>acc-1</accountId>" +
                "    <bankId>bank-1</bankId>" +
                "    <currency>EUR</currency>" +
                "    <iban>EU12345678901234567890</iban>" +
                "    <bic>BANKBIC</bic>" +
                "  </Info>" +
                "  <TransactionList>" +
                "    <Transaction>" +
                "      <operationId>111</operationId>" +
                "      <orderId>222</orderId>" +
                "      <date>2025-11-03</date>" +
                "      <amount>123.45</amount>" +
                "      <note>payment</note>" +
                "    </Transaction>" +
                "  </TransactionList>" +
                "</MerchantStatement>";

        JAXBContext ctx = JAXBContext.newInstance(MerchantStatement.class);
        Unmarshaller u = ctx.createUnmarshaller();
        MerchantStatement ms = (MerchantStatement) u.unmarshal(new StringReader(xml));

        assertNotNull(ms);
        assertNotNull(ms.getTransactionList());
        assertEquals(1, ms.getTransactionList().getTransaction().size());
        MerchantStatement.TransactionList.Transaction t = ms.getTransactionList().getTransaction().get(0);
        assertEquals(111L, t.getOperationId());
        assertEquals(222L, t.getOrderId());
        assertNotNull(t.getDate());
        assertEquals(new BigDecimal("123.45"), t.getAmount());
        assertEquals("payment", t.getNote());
    }

    @Test
    public void marshalRoundTrip() throws Exception {
        MerchantStatement ms = new MerchantStatement();
        MerchantStatement.Info info = new MerchantStatement.Info();
        info.setAccountId("acc-2");
        info.setBankId("bank-2");
        info.setCurrency("CZK");
        info.setIban("CZ6508000000001234567899");
        info.setBic("GIBACZPX");
        ms.setInfo(info);

        MerchantStatement.TransactionList txList = new MerchantStatement.TransactionList();
        MerchantStatement.TransactionList.Transaction tx = new MerchantStatement.TransactionList.Transaction();
        tx.setOperationId(555L);
        tx.setOrderId(666L);
        tx.setAmount(new BigDecimal("9.99"));
        txList.getTransaction().add(tx);
        ms.setTransactionList(txList);

        JAXBContext ctx = JAXBContext.newInstance(MerchantStatement.class);
        Marshaller m = ctx.createMarshaller();
        m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);

        StringWriter w = new StringWriter();
        m.marshal(ms, w);
        String xmlOut = w.toString();
        assertTrue(xmlOut.contains("MerchantStatement"));

        Unmarshaller u = ctx.createUnmarshaller();
        MerchantStatement ms2 = (MerchantStatement) u.unmarshal(new StringReader(xmlOut));
        assertNotNull(ms2);
        assertNotNull(ms2.getInfo());
        assertEquals("acc-2", ms2.getInfo().getAccountId());
        assertNotNull(ms2.getTransactionList());
        assertEquals(1, ms2.getTransactionList().getTransaction().size());
        assertEquals(555L, ms2.getTransactionList().getTransaction().get(0).getOperationId());
    }
}

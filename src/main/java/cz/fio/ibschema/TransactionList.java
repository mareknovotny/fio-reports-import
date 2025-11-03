package cz.fio.ibschema;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
public class TransactionList {
    @XmlElement(name = "Transaction")
    private List<Transaction> transaction;

    public TransactionList() {}

    public List<Transaction> getTransaction() { return transaction; }
    public void setTransaction(List<Transaction> transaction) { this.transaction = transaction; }
}

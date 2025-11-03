package cz.fio.ibschema;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlRootElement(name = "AccountStatement")
@XmlAccessorType(XmlAccessType.FIELD)
public class AccountStatement {
    @XmlElement(name = "Info")
    private Info info;

    @XmlElement(name = "TransactionList")
    private TransactionList transactionList;

    public AccountStatement() {}

    public Info getInfo() { return info; }
    public void setInfo(Info info) { this.info = info; }

    public TransactionList getTransactionList() { return transactionList; }
    public void setTransactionList(TransactionList transactionList) { this.transactionList = transactionList; }
}

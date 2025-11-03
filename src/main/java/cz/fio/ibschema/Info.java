package cz.fio.ibschema;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import java.math.BigDecimal;
import java.time.LocalDate;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@XmlAccessorType(XmlAccessType.FIELD)
public class Info {
    @XmlElement(name = "accountId")
    private String accountId;

    @XmlElement(name = "bankId")
    private String bankId;

    @XmlElement(name = "currency")
    private String currency;

    @XmlElement(name = "iban")
    private String iban;

    @XmlElement(name = "bic")
    private String bic;

    @XmlElement(name = "openingBalance")
    private BigDecimal openingBalance;

    @XmlElement(name = "closingBalance")
    private BigDecimal closingBalance;

    @XmlElement(name = "dateStart")
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate dateStart;

    @XmlElement(name = "dateEnd")
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate dateEnd;

    // optional numeric lists from XSD
    @XmlElement(name = "yearList")
    private Integer yearList;

    @XmlElement(name = "idList")
    private Integer idList;

    @XmlElement(name = "idFrom")
    private Integer idFrom;

    @XmlElement(name = "idTo")
    private Integer idTo;

    @XmlElement(name = "idLastDownload")
    private Integer idLastDownload;

    public Info() {}

    // Getters and setters (only a few shown for brevity)
    public String getAccountId() { return accountId; }
    public void setAccountId(String accountId) { this.accountId = accountId; }

    public String getBankId() { return bankId; }
    public void setBankId(String bankId) { this.bankId = bankId; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getIban() { return iban; }
    public void setIban(String iban) { this.iban = iban; }

    public String getBic() { return bic; }
    public void setBic(String bic) { this.bic = bic; }

    public BigDecimal getOpeningBalance() { return openingBalance; }
    public void setOpeningBalance(BigDecimal openingBalance) { this.openingBalance = openingBalance; }

    public BigDecimal getClosingBalance() { return closingBalance; }
    public void setClosingBalance(BigDecimal closingBalance) { this.closingBalance = closingBalance; }

    public LocalDate getDateStart() { return dateStart; }
    public void setDateStart(LocalDate dateStart) { this.dateStart = dateStart; }

    public LocalDate getDateEnd() { return dateEnd; }
    public void setDateEnd(LocalDate dateEnd) { this.dateEnd = dateEnd; }

    public Integer getYearList() { return yearList; }
    public void setYearList(Integer yearList) { this.yearList = yearList; }

    public Integer getIdList() { return idList; }
    public void setIdList(Integer idList) { this.idList = idList; }

    public Integer getIdFrom() { return idFrom; }
    public void setIdFrom(Integer idFrom) { this.idFrom = idFrom; }

    public Integer getIdTo() { return idTo; }
    public void setIdTo(Integer idTo) { this.idTo = idTo; }

    public Integer getIdLastDownload() { return idLastDownload; }
    public void setIdLastDownload(Integer idLastDownload) { this.idLastDownload = idLastDownload; }
}

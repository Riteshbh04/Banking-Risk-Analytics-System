package com.banking.risk.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "transaction_risk_features")
public class TransactionRiskFeature {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "risk_feature_id")
    private Integer riskFeatureId;

    @Column(name = "transaction_id")
    private Integer transactionId;

    @Column(name = "ic_business_risk")
    private String icBusinessRisk;

    @Column(name = "cp_business_risk")
    private String cpBusinessRisk;

    @Column(name = "channel_risk")
    private String channelRisk;

    @Column(name = "ic_geo_risk")
    private String icGeoRisk;

    @Column(name = "cp_geo_risk")
    private String cpGeoRisk;

    @Column(name = "ic_cust_type_risk")
    private String icCustTypeRisk;

    @Column(name = "cp_cust_type_risk")
    private String cpCustTypeRisk;

    @Column(name = "product_risk")
    private String productRisk;

    @Column(name = "tran_type_risk")
    private String tranTypeRisk;

    @Column(name = "currency_risk")
    private String currencyRisk;

    @Column(name = "wl_ic")
    private String wlIc;

    @Column(name = "wl_cp")
    private String wlCp;

    public Integer getRiskFeatureId() {
        return riskFeatureId;
    }

    public void setRiskFeatureId(Integer riskFeatureId) {
        this.riskFeatureId = riskFeatureId;
    }

    public Integer getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Integer transactionId) {
        this.transactionId = transactionId;
    }

    public String getIcBusinessRisk() {
        return icBusinessRisk;
    }

    public void setIcBusinessRisk(String icBusinessRisk) {
        this.icBusinessRisk = icBusinessRisk;
    }

    public String getCpBusinessRisk() {
        return cpBusinessRisk;
    }

    public void setCpBusinessRisk(String cpBusinessRisk) {
        this.cpBusinessRisk = cpBusinessRisk;
    }

    public String getChannelRisk() {
        return channelRisk;
    }

    public void setChannelRisk(String channelRisk) {
        this.channelRisk = channelRisk;
    }

    public String getIcGeoRisk() {
        return icGeoRisk;
    }

    public void setIcGeoRisk(String icGeoRisk) {
        this.icGeoRisk = icGeoRisk;
    }

    public String getCpGeoRisk() {
        return cpGeoRisk;
    }

    public void setCpGeoRisk(String cpGeoRisk) {
        this.cpGeoRisk = cpGeoRisk;
    }

    public String getIcCustTypeRisk() {
        return icCustTypeRisk;
    }

    public void setIcCustTypeRisk(String icCustTypeRisk) {
        this.icCustTypeRisk = icCustTypeRisk;
    }

    public String getCpCustTypeRisk() {
        return cpCustTypeRisk;
    }

    public void setCpCustTypeRisk(String cpCustTypeRisk) {
        this.cpCustTypeRisk = cpCustTypeRisk;
    }

    public String getProductRisk() {
        return productRisk;
    }

    public void setProductRisk(String productRisk) {
        this.productRisk = productRisk;
    }

    public String getTranTypeRisk() {
        return tranTypeRisk;
    }

    public void setTranTypeRisk(String tranTypeRisk) {
        this.tranTypeRisk = tranTypeRisk;
    }

    public String getCurrencyRisk() {
        return currencyRisk;
    }

    public void setCurrencyRisk(String currencyRisk) {
        this.currencyRisk = currencyRisk;
    }

    public String getWlIc() {
        return wlIc;
    }

    public void setWlIc(String wlIc) {
        this.wlIc = wlIc;
    }

    public String getWlCp() {
        return wlCp;
    }

    public void setWlCp(String wlCp) {
        this.wlCp = wlCp;
    }
}
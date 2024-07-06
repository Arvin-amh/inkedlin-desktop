package Com.Arvian.server.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Date;

public class TamasInfo {
    @JsonProperty("email")
    private String email;
    @JsonProperty("profLink")
    private  String profLink;
    @JsonProperty("phoneNumber")
    private String phoneNumber;
    @JsonProperty("phoneType")
    private String phoneType;
    @JsonProperty("Address")
    private String Address;
    @JsonProperty("birthday")
    private Date birthday;
    @JsonProperty("Siasat")
    private String Siasat;
    public TamasInfo() {
    }
    public TamasInfo(String profLink, String email, String phoneNumber, String phoneType, String address, String siasat) {
        this.profLink = profLink;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.phoneType = phoneType;
        Address = address;
        Siasat = siasat;
    }
    public TamasInfo(String profLink, String email, String phoneNumber, String phoneType, String address, Date birthday, String siasat) {
        this.profLink = profLink;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.phoneType = phoneType;
        Address = address;
        this.birthday = birthday;
        Siasat = siasat;
    }
    public TamasInfo(String email, String phoneNumber, String phoneType) {
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.phoneType = phoneType;
    }
    public String getProfLink() {
        return profLink;
    }

    public void setProfLink(String profLink) {
        this.profLink = profLink;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPhoneType() {
        return phoneType;
    }

    public void setPhoneType(String phoneType) {
        this.phoneType = phoneType;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public String getSiasat() {
        return Siasat;
    }

    public void setSiasat(String siasat) {
        Siasat = siasat;
    }
}

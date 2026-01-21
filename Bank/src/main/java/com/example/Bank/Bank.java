package com.example.Bank;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Bank {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer C_id;
    private String C_name;
    private Integer Acc_no;
    private String Ifsc;

    public Bank(){

    }

    public Bank(Integer C_id, String C_name, String Ifsc, Integer Acc_no) {
        this.C_id = C_id;
        this.C_name = C_name;
        this.Acc_no = Acc_no;
        this.Ifsc = Ifsc;

    }

    public Integer getC_id() {
        return C_id;
    }

    public String getC_name() {
        return C_name;
    }

    public Integer getAcc_no() {
        return Acc_no;
    }

    public String getIfsc() {
        return Ifsc;
    }

    public void setC_id(Integer C_id) {
        C_id = C_id;
    }

    public void setC_name(String C_name) {
        C_name = C_name;
    }

    public void setAcc_no(Integer Acc_no) {
        Acc_no = Acc_no;
    }

    public void setIfsc(String Ifsc) {
        Ifsc = Ifsc;
    }
}

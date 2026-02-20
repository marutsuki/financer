package io.marutsuki.repositories.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

import java.util.Date;

@Entity
public class Transaction extends PanacheEntity {
    public Transaction() { }
    public String account;
    public Date date;
    public String narrative;
    public double debitAmount;
    public double creditAmount;
    public String category;
}
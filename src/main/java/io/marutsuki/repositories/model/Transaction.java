package io.marutsuki.repositories.model;

import com.opencsv.bean.CsvBindByName;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

import java.util.Date;

@Entity
public class Transaction extends PanacheEntity {
    public Transaction() { }

    @CsvBindByName(column = "ID")
    public String id;

    @CsvBindByName(column = "Date")
    public Date date;

    @CsvBindByName(column = "Narrative")
    public String narrative;

    @CsvBindByName(column = "Debit Amount")
    public double debitAmount;

    @CsvBindByName(column = "Credit Amount")
    public double creditAmount;

    @CsvBindByName(column = "Category")
    public String category;
}
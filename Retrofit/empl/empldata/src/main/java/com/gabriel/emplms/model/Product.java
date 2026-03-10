package com.gabriel.emplms.model;
import lombok.Data;
import java.util.Date;

@Data
public class Product{
	int id;
	String name;
	String description;
	double price;
	int quantity;
	String category;
}

package com.noelse.recruit.tester.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * The user domain object.
 */
public class User
{
    public String name;
    Address address;
    private List<Purchase> purchases = new ArrayList<>();

    public void setAddress (String road, String postcode, String country)
    {
        if(postcode == null || postcode.isBlank()) {
            throw new IllegalArgumentException("Postcode cannot be blank");
        }
        if(road == null || road.isBlank()) {
            throw new IllegalArgumentException("road cannot be blank");
        }
        this.address = new Address(road, country, postcode);
    }

    public void addPurchase(String id, LocalDate purchaseDate, Float price, Integer quantity)
    {
        this.purchases.add(new Purchase(id, purchaseDate, price, quantity));
    }

    private record Address(String road, String country, String postcode)
    {

    }

    public record Purchase(String id, LocalDate purchaseDate, Float price, Integer quantity)
    {

    }

    public List<Purchase> getPurchases()
    {
        return purchases;
    }

    public String getName()
    {
        return name;
    }

    public Address getAddress()
    {
        return address;
    }

    @Override
    public boolean equals(Object o)
    {
       return o.getClass().equals(this.getClass());
    }

    @Override
    public int hashCode()
    {
        return Address.class.hashCode();
    }
}

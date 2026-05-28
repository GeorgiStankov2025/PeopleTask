package com.georgistankov;

import java.util.ArrayList;
import java.util.List;

public class Gym {

    private List<Person> people=new ArrayList<>();

    public Gym()
    {

    }

    public void addPerson(Person p)
    {
        people.add(p);
    }

    public List<Person> getPeople() {
        return people;
    }

    public int calculateTotalRevenue()
    {

        int sum=0;

        for(Person p:people)
        {

            sum+=p.getMonthlyFee();

        }

        return sum;

    }

}

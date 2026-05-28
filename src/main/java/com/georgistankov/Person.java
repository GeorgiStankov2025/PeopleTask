package com.georgistankov;

public abstract class Person {

    private int id;
    private String name;
    private String email;

    protected Person() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if(email.contains("@"))
        {
            this.email=email;
        }
        else
        {
            throw new InvalidEmailException("Invalid email");
        }
    }

    protected abstract int getMonthlyFee();

}

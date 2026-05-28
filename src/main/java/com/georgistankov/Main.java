package com.georgistankov;

public class Main {
    public static void main(String[] args) {

        try {
            Gym gym = new Gym();

            Person person1 = new Trainer(TrainerSpeciality.Cardio);
            person1.setId(1);
            person1.setName("Ivan");
            person1.setEmail("ivan@abv.bg");

            Person person2 = new Member(MembershipType.Silver);
            person2.setId(2);
            person2.setName("Dragan");
            person2.setEmail("dragan@abv.bg");

            Person person3 = new Member(MembershipType.Gold);
            person3.setId(3);
            person3.setName("Petkan");
            person3.setEmail("petkan@abv.bg");

            Person person4 = new Member(MembershipType.Gold);
            person4.setId(4);
            person4.setName("Georgi");
            person4.setEmail("abv.bg");

            gym.addPerson(person1);
            gym.addPerson(person2);
            gym.addPerson(person3);
            gym.addPerson(person4);

            System.out.println("People in the gym:");

            for (Person p : gym.getPeople())
            {

                System.out.println("Name:  "+
                        p.getName()+" Email: "
                        +p.getEmail()+ " Revenue: "+
                        p.getMonthlyFee());
            }

            System.out.println("Total revenue: "
                    + gym.calculateTotalRevenue());

        }
        catch (InvalidEmailException ex)
        {
            System.out.println(ex.getMessage());
        }
    }
}
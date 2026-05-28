package com.georgistankov;

public class Trainer extends Person{


    private TrainerSpeciality speciality;

    public Trainer(TrainerSpeciality speciality) {
        this.speciality = speciality;
    }


    public TrainerSpeciality getSpeciality() {
        return speciality;
    }

    public void setSpeciality(TrainerSpeciality speciality) {
        this.speciality = speciality;
    }

    @Override
    public int getMonthlyFee()
    {
        return 0;
    }

}

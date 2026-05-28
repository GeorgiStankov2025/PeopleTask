package com.georgistankov;

public class Member extends Person{

    private MembershipType membershipType;

    public Member(MembershipType membershipType) {
        this.membershipType = membershipType;
    }

    public MembershipType getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(MembershipType membershipType) {
        this.membershipType = membershipType;
    }

    @Override
    public int getMonthlyFee()
    {
        if(this.membershipType==MembershipType.Silver)
        {
            return 30;
        }
        else
        {
            return 50;
        }
    }

}

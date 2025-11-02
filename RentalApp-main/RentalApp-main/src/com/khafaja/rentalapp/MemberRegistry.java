package com.khafaja.rentalapp;

import java.util.ArrayList;
import java.util.List;

public final class MemberRegistry {
    private static final List<Member> members = new ArrayList<>();

    private MemberRegistry() {
    }

    public static List<Member> getMembers() {
        return members;
    }

    public static void addMember(Member member) {
        members.add(member);
    }

}

package com.khafaja.rentalapp;

import java.util.List;

public class MembershipService {
    public void addMember(String name, String status) {
        Member member = new Member(generateId(), name, status);
        MemberRegistry.addMember(member);
    }

    public Member getMemberById(int id) {
        return MemberRegistry.getMembers().stream()
                .filter(member -> member.getId() == id)
                .findFirst()
                .orElse(null);


    }

    public void modifyMemberById(int id, String status) {
        for (Member member : MemberRegistry.getMembers()) {
            if (member.getId() == id) {
                member.setStatus(status);
            }
        }
    }

    public List<Member> searchMember(String query) {

        return MemberRegistry.getMembers().stream()
                .filter(member -> member.getName().toLowerCase().contains(query.toLowerCase()) || member.getStatus().toLowerCase().contains(query.toLowerCase()) || String.valueOf(member.getId()).contains(query))
                .toList();
    }

    private int generateId() {
        return MemberRegistry.getMembers().size() + 1;
    }
}

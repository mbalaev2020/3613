package com.learningjava.dto;

public record User(String userId, String password, String fullName) {
    public static User populate(String[] data) {
        return new User(data[0], data[1], data[2]);
    }
    public static User populate(String row) {
        if (row == null || row.isEmpty()) {
            return null;
        }
        return null;
    }
}
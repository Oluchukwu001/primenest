package com.example.primenest.utils;

public interface SoftDeletable {
    void setDeleted(boolean deleted);
    boolean isDeleted();
}
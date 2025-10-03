package com.bookstore.model;

import java.io.Serializable;
import java.util.Objects;

public class RatingKey_23110331 implements Serializable {
    private int user;
    private int book;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RatingKey_23110331)) return false;
        RatingKey_23110331 that = (RatingKey_23110331) o;
        return user == that.user && book == that.book;
    }

    @Override
    public int hashCode() {
        return Objects.hash(user, book);
    }
}

package kz.cart;

public enum Category {
    ELECTRONICS("Электроника"),
    CLOTHES("Одежда"),
    COSMETICS("Косметика"),
    BOOKS("Книги"),
    ACCESSORIES("Аксессуары");

    private final String displayName;

    Category(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
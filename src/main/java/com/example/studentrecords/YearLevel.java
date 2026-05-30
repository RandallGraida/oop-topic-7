package com.example.studentrecords;

public enum YearLevel {
    FIRST_YEAR("1st Year"),
    SECOND_YEAR("2nd Year"),
    THIRD_YEAR("3rd Year"),
    FOURTH_YEAR("4th Year");

    private final String displayName;

    YearLevel(String displayName) {
        this.displayName = displayName;
    }

    public static YearLevel fromDisplayName(String displayName) {
        for (YearLevel yearLevel : values()) {
            if (yearLevel.displayName.equals(displayName)) {
                return yearLevel;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return displayName;
    }
}

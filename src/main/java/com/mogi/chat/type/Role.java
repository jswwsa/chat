package com.mogi.chat.type;

public enum Role {
    ROLE_CUSTOMER,
    ROLE_MANAGER,
    ROLE_ADMIN;

    public String getValues() {
        String result = "";

        for (int i = 0; i <= this.ordinal(); i++) {
            if (i != 0) {
                result += ",";
            }
            result += Role.values()[i];
        }

        return result;
    }
}

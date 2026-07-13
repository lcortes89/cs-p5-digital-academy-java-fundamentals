package org.factoriaf5.data_types.non_primitive_types;

public enum Team {
    
    BARÇA("FC Barcelona"),
    REAL_MADRID("Real Madrid"),
    SEVILLA("Sevilla"),
    VILLAREAL("Villareal");

    String name;

    Team(String string) {
        name = string;
    }

    public String getName() {
        return name;
    }

}

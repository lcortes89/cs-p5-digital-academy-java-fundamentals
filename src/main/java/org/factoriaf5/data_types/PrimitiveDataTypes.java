package org.factoriaf5.data_types;

public class PrimitiveDataTypes {
    
    public void primitiveDataList() {

        // byte : -128 to 127
        byte firstByte = 100;
        System.out.println("byte: " + firstByte);

        // short : -32,768 to 32,767
        short firstShort = 32767;
        System.out.println("short: " + firstShort);

        // int : -2.147.483.648 to 2.147.483.647
        int firstInt = 1000000;
        System.out.println("int: " + firstInt);

        // long : -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807
        long firstLong = 100000000;
        System.out.println("long: " + firstLong);

        // float : Sufficient for storing 6 to 7 decimal digits
        float firstFloat = 1.1234567f;
        System.out.println("float: " + firstFloat);

        // double : Sufficient for storing 15 decimal digits
        double firstDouble = 12.31456987456321455632221212;
        System.out.println("double: " + firstDouble);

        // boolean : just true or false
        boolean firstBoolean = false;
        System.out.println("boolean: " + firstBoolean);

        // char : single character/letter or ASCII values
        // https://elcodigoascii.com.ar/
        char letter = 'D';
        char letter2 = 65; // A
        System.out.println("char: " + letter);
        System.out.println("char 2: " + letter2);
    }

}

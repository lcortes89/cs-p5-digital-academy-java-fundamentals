package org.factoriaf5.data_types;

public class Character {
    
    public String name;
    public String city;
    public String firstName;
    public String lastName;
    public String address;
    public String cp;
    public String country;
    public String continent;

    // Constructor con inicialización de más de 7 atributos malo = SMELL
    public Character(String name, String city, String firstName, String lastName, String address, String cp,
            String country, String continent) {
        this.name = name;
        this.city = city;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.cp = cp;
        this.country = country;
        this.continent = continent;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCp() {
        return cp;
    }

    public void setCp(String cp) {
        this.cp = cp;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getContinent() {
        return continent;
    }

    public void setContinent(String continent) {
        this.continent = continent;
    }

}

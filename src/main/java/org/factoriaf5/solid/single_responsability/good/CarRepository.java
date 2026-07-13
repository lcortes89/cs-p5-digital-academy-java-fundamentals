package org.factoriaf5.solid.single_responsability.good;

public class CarRepository {
    
    public CarRepository() {
    }

    public String save(Car car) {
        return "guardar en DB el coche con marca " + car.getBrand();
    }

    public String delete(Long id) {
        return "Coche con identificador número " + id + " borrado.";
    }

}

package model;

public class Pet {

    private String breed;
    private String color;
    private String size;
    private double adoptionPrice;

    public Pet(String breed, String color, String size, double adoptionPrice) {
        this.breed = breed;
        this.color = color;
        this.size = size;
        this.adoptionPrice = adoptionPrice;
    }

    public String getBreed() {
        return breed;
    }

    public String getColor() {
        return color;
    }

    public String getSize() {
        return size;
    }

    public double getAdoptionPrice() {
        return adoptionPrice;
    }
}
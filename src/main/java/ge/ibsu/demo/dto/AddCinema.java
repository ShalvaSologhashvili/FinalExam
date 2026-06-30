package ge.ibsu.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class AddCinema {
    @NotBlank
    private String name;
    @NotBlank
    private String address;
    @NotBlank
    private String city;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
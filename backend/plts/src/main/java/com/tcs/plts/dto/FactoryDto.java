package com.tcs.plts.dto;

public class FactoryDto {
    private Long id;
    private String name;
    private String factoryCode;
    private String location;
    private String city;
    private String country;
    private String capacity;
    private String status;

    public FactoryDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getFactoryCode() { return factoryCode; }
    public void setFactoryCode(String factoryCode) { this.factoryCode = factoryCode; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getCapacity() { return capacity; }
    public void setCapacity(String capacity) { this.capacity = capacity; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public static FactoryDtoBuilder builder() { return new FactoryDtoBuilder(); }

    public static class FactoryDtoBuilder {
        private FactoryDto dto = new FactoryDto();
        public FactoryDtoBuilder id(Long id) { dto.setId(id); return this; }
        public FactoryDtoBuilder name(String name) { dto.setName(name); return this; }
        public FactoryDtoBuilder factoryCode(String factoryCode) { dto.setFactoryCode(factoryCode); return this; }
        public FactoryDtoBuilder location(String location) { dto.setLocation(location); return this; }
        public FactoryDtoBuilder city(String city) { dto.setCity(city); return this; }
        public FactoryDtoBuilder country(String country) { dto.setCountry(country); return this; }
        public FactoryDtoBuilder capacity(String capacity) { dto.setCapacity(capacity); return this; }
        public FactoryDtoBuilder status(String status) { dto.setStatus(status); return this; }
        public FactoryDto build() { return dto; }
    }
}

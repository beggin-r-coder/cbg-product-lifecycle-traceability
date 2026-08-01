package com.tcs.plts.dto;

import java.time.LocalDateTime;

public class OrganizationResponseDto {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private String organizationType;
    private String industry;
    private String country;
    private String state;
    private String city;
    private String address;
    private String postalCode;
    private String gstNumber;
    private String registrationNumber;
    private String logoUrl;
    private String website;
    private String status;
    private LocalDateTime createdAt;

    public OrganizationResponseDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getOrganizationType() { return organizationType; }
    public void setOrganizationType(String organizationType) { this.organizationType = organizationType; }

    public String getIndustry() { return industry; }
    public void setIndustry(String industry) { this.industry = industry; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }

    public String getGstNumber() { return gstNumber; }
    public void setGstNumber(String gstNumber) { this.gstNumber = gstNumber; }

    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String registrationNumber) { this.registrationNumber = registrationNumber; }

    public String getLogoUrl() { return logoUrl; }
    public void setLogoUrl(String logoUrl) { this.logoUrl = logoUrl; }

    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static OrganizationResponseDtoBuilder builder() { return new OrganizationResponseDtoBuilder(); }

    public static class OrganizationResponseDtoBuilder {
        private OrganizationResponseDto dto = new OrganizationResponseDto();
        public OrganizationResponseDtoBuilder id(Long id) { dto.setId(id); return this; }
        public OrganizationResponseDtoBuilder name(String name) { dto.setName(name); return this; }
        public OrganizationResponseDtoBuilder email(String email) { dto.setEmail(email); return this; }
        public OrganizationResponseDtoBuilder phone(String phone) { dto.setPhone(phone); return this; }
        public OrganizationResponseDtoBuilder organizationType(String type) { dto.setOrganizationType(type); return this; }
        public OrganizationResponseDtoBuilder industry(String ind) { dto.setIndustry(ind); return this; }
        public OrganizationResponseDtoBuilder country(String country) { dto.setCountry(country); return this; }
        public OrganizationResponseDtoBuilder state(String state) { dto.setState(state); return this; }
        public OrganizationResponseDtoBuilder city(String city) { dto.setCity(city); return this; }
        public OrganizationResponseDtoBuilder address(String addr) { dto.setAddress(addr); return this; }
        public OrganizationResponseDtoBuilder postalCode(String code) { dto.setPostalCode(code); return this; }
        public OrganizationResponseDtoBuilder gstNumber(String gst) { dto.setGstNumber(gst); return this; }
        public OrganizationResponseDtoBuilder registrationNumber(String reg) { dto.setRegistrationNumber(reg); return this; }
        public OrganizationResponseDtoBuilder logoUrl(String logo) { dto.setLogoUrl(logo); return this; }
        public OrganizationResponseDtoBuilder website(String web) { dto.setWebsite(web); return this; }
        public OrganizationResponseDtoBuilder status(String status) { dto.setStatus(status); return this; }
        public OrganizationResponseDtoBuilder createdAt(LocalDateTime dt) { dto.setCreatedAt(dt); return this; }
        public OrganizationResponseDto build() { return dto; }
    }
}

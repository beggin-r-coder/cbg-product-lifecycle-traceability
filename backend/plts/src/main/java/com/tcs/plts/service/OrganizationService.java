package com.tcs.plts.service;

import com.tcs.plts.dto.*;
import com.tcs.plts.entity.*;
import com.tcs.plts.exception.BadRequestException;
import com.tcs.plts.repository.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class OrganizationService {

    private final OrganizationRepository orgRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final ManufacturerRepository manufacturerRepository;
    private final FactoryRepository factoryRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthService authService;

    public OrganizationService(OrganizationRepository orgRepository, UserRepository userRepository, RoleRepository roleRepository, ManufacturerRepository manufacturerRepository, FactoryRepository factoryRepository, PasswordEncoder passwordEncoder, AuthService authService) {
        this.orgRepository = orgRepository;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.manufacturerRepository = manufacturerRepository;
        this.factoryRepository = factoryRepository;
        this.passwordEncoder = passwordEncoder;
        this.authService = authService;
    }

    @Transactional
    public AuthResponse registerOrganization(OrgRegistrationDto dto) {
        if (orgRepository.existsByEmail(dto.getEmail())) {
            throw new BadRequestException("Organization email already exists");
        }
        if (dto.getGstNumber() != null && orgRepository.existsByGstNumber(dto.getGstNumber())) {
            throw new BadRequestException("GST Number already registered");
        }

        Organization org = Organization.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .organizationType(dto.getOrganizationType() != null ? dto.getOrganizationType() : "MANUFACTURER")
                .industry(dto.getIndustry() != null ? dto.getIndustry() : "AUTOMOTIVE")
                .country(dto.getCountry())
                .state(dto.getState())
                .city(dto.getCity())
                .address(dto.getAddress())
                .postalCode(dto.getPostalCode())
                .gstNumber(dto.getGstNumber())
                .registrationNumber(dto.getRegistrationNumber())
                .logoUrl(dto.getLogoUrl())
                .website(dto.getWebsite())
                .status(Organization.OrgStatus.APPROVED)
                .build();

        org = orgRepository.save(org);

        Role companyOwnerRole = roleRepository.findByName(RoleName.COMPANY_OWNER)
                .orElseGet(() -> roleRepository.save(new Role(null, RoleName.COMPANY_OWNER, "Company Owner")));
        Role manufacturerRole = roleRepository.findByName(RoleName.MANUFACTURER)
                .orElseGet(() -> roleRepository.save(new Role(null, RoleName.MANUFACTURER, "Manufacturer")));

        Set<Role> roles = new HashSet<>(List.of(companyOwnerRole, manufacturerRole));

        User owner = User.builder()
                .fullName(dto.getName() + " Admin")
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .phone(dto.getPhone())
                .enabled(true)
                .emailVerified(true)
                .organization(org)
                .roles(roles)
                .build();

        userRepository.save(owner);

        Manufacturer mfg = Manufacturer.builder()
                .name(org.getName() + " Mfg Division")
                .code("MFG-" + org.getId())
                .licenseNumber(dto.getRegistrationNumber())
                .organization(org)
                .contactPerson(owner.getFullName())
                .contactEmail(org.getEmail())
                .contactPhone(org.getPhone())
                .build();
        manufacturerRepository.save(mfg);

        Factory defaultFactory = Factory.builder()
                .name(org.getName() + " Plant 01")
                .factoryCode("FAC-" + org.getId() + "-01")
                .location(dto.getCity() + ", " + dto.getCountry())
                .city(dto.getCity())
                .country(dto.getCountry())
                .capacity("50,000 Units/Month")
                .organization(org)
                .status("ACTIVE")
                .build();
        factoryRepository.save(defaultFactory);

        return authService.authenticateUser(new AuthRequest(dto.getEmail(), dto.getPassword()));
    }
}

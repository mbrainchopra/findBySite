package org.example.findbysite.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String ticketNo;

    private String userUid;

    @NotBlank(message = "Item name is required")
    private String itemName;

    @NotBlank(message = "Description is required")
    @Size(min = 10, message = "Description must be at least 10 characters")
    @Column(length = 1000)
    private String description;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;
    @DecimalMin(value = "0.0", inclusive = true, message = "Reward must be positive")
    private Double reward;

    @NotBlank(message = "Contact number required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Enter valid 10 digit number")
    private String contactNumber;

    private String contactAddress;

    @Pattern(regexp = "^[0-9]{10}$", message = "Enter valid 10 digit WhatsApp number")
    private String whatsappNumber;

    @Enumerated(EnumType.STRING)
    private ItemType type;

    private String imageName;

    @Enumerated(EnumType.STRING)
    private ItemStatus status;

    private LocalDateTime createdAt;
}
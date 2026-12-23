package org.example.bookingservice.models.entities;

import jakarta.persistence.*;
import lombok.*;
import org.example.bookingservice.models.constants.BookingStatus;

@Entity
@Table(name = "bookings")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "room_name")
    private String roomName;

    @Column(name = "customer_name")
    private String customerName;

    @Column(name = "email")
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private BookingStatus status;
}

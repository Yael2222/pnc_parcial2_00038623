package com.example.parcial2_pnc_00038623.entity;
import com.example.parcial2_pnc_00038623.enums.MagicType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "magic_providers")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class MagicProvider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MagicType type;
}
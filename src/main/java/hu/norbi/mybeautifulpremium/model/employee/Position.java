package hu.norbi.mybeautifulpremium.model.employee;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Position {

    @Id
    @SequenceGenerator(
            name = "position_seq",
            sequenceName = "position_seq",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "position_seq"
    )
    private Long id;

    private String positionName;

    @ManyToOne
    @JoinColumn(name = "commission_scheme_id")
    private CommissionScheme  commissionScheme;



}
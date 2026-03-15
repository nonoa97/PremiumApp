package hu.norbi.mybeautifulpremium.model.employee;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CommissionScheme {

    @Id
    @SequenceGenerator(
            name = "commission_scheme_seq",
            sequenceName = "commission_scheme_seq",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "commission_scheme_seq"
    )
    private Long id;

    private String name;

    @OneToMany(mappedBy = "commissionScheme")
    private List<CommissionTier> tiers = new ArrayList<>();
}

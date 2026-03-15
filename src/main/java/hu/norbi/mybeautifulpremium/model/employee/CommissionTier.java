package hu.norbi.mybeautifulpremium.model.employee;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CommissionTier {

    @Id
    @SequenceGenerator(
            name = "commission_tier_seq",
            sequenceName = "commission_tier_seq",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "commission_tier_seq"
    )
    private Long id;


    @ManyToOne
    @JoinColumn(name = "commission_scheme_id")
    private CommissionScheme commissionScheme;

    private Integer lowerBound;
    private Integer upperBound;
    private Integer percentage;

}

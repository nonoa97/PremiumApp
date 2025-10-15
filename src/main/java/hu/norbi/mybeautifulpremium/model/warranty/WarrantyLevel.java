package hu.norbi.mybeautifulpremium.model.warranty;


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
public class WarrantyLevel {

    @Id
    @SequenceGenerator(
            name = "warranty_level_seq",
            sequenceName = "warranty_level_seq",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "warranty_level_seq"
    )
    private long id;

    private String level;

    private boolean isMonthly;
}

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
public class Warranty {

    @Id
    @SequenceGenerator(
            name = "warranty_seq",
            sequenceName = "warranty_seq",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "warranty_seq"
    )
    private long id;

    private int price;

    private boolean isCorporate;

    private int multiplier;

    @ManyToOne
    private PriceRange priceRange;

    @ManyToOne
    private WarrantyLevel warrantyLevel;

    @ManyToOne
    private WarrantyType warrantyType;
}

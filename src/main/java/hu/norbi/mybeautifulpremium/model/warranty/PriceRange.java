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
public class PriceRange {


    @Id
    @SequenceGenerator(
            name = "price_range_seq",
            sequenceName = "price_range_seq",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "price_range_seq"
    )
    private long id;

    private int minPrice;


    private int maxPrice;

}

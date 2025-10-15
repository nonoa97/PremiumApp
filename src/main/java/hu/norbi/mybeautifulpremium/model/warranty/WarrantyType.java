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
public class WarrantyType {

    @Id
    @SequenceGenerator(
            name = "warranty_type_seq",
            sequenceName = "warranty_type_seq",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "warranty_type_seq"
    )
    private long id;

    private String type;

}

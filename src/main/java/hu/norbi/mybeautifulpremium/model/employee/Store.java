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
public class Store {

    @Id
    @SequenceGenerator(
            name = "store_seq",
            sequenceName = "store_seq",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "store_seq"
    )
    private Integer  id;
    @Column(unique = true)
    private String storeCode;
    private String address;
}

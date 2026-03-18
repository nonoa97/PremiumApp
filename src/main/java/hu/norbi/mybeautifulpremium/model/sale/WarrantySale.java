package hu.norbi.mybeautifulpremium.model.sale;

import hu.norbi.mybeautifulpremium.model.employee.Employee;
import hu.norbi.mybeautifulpremium.model.employee.Store;
import hu.norbi.mybeautifulpremium.model.warranty.Warranty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WarrantySale {

    @Id
    @SequenceGenerator(
            name = "warranty_sale_seq",
            sequenceName = "warranty_sale_seq",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "warranty_sale_seq"
    )
    private Long id;

    @ManyToOne
    @JoinColumn(name = "employee_code")
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "warranty_id")
    private Warranty  warranty;

    @ManyToOne
    @JoinColumn(name = "store_id")
    private Store store;

    private LocalDate date;

    private int commissionAmount;


}

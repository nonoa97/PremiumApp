package hu.norbi.mybeautifulpremium.model.employee;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    private Integer employeeCode;
    private String email;
    private String password;
    private String firstName;
    private String lastName;

    @ManyToOne
    @JoinColumn(name = "store_id")
    private Store store;

    @ManyToOne
    @JoinColumn(name = "position_id")
    private Position position;

    @OneToMany(mappedBy = "employee")
    private List<Schedule> schedules;

    @ElementCollection(targetClass = Department.class)
    @CollectionTable(
            name = "department",
            joinColumns = @JoinColumn(name = "employee_code")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "department_name", nullable = false)
    private Set<Department> departments = new HashSet<>();

    @ElementCollection(targetClass = Authority.class)
    @CollectionTable(
            name = "employee_authorities",
            joinColumns = @JoinColumn(name = "employee_code")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "authority", nullable = false)
    private Set<Authority> authorities = new HashSet<>();


}

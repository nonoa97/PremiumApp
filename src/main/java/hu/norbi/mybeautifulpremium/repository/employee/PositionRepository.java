package hu.norbi.mybeautifulpremium.repository.employee;

import hu.norbi.mybeautifulpremium.model.employee.Position;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PositionRepository extends JpaRepository<Position,Long>
{
}

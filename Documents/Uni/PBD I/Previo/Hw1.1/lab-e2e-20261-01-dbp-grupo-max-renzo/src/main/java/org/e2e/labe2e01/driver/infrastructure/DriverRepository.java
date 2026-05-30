package org.e2e.labe2e01.driver.infrastructure;

import java.util.List; // Importar List
import org.e2e.labe2e01.driver.domain.Category; // Asegúrate de importar Category
import org.e2e.labe2e01.driver.domain.Driver;
import org.e2e.labe2e01.user.infrastructure.BaseUserRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DriverRepository extends BaseUserRepository<Driver> {
    List<Driver> findAllByCategory(Category category);
}

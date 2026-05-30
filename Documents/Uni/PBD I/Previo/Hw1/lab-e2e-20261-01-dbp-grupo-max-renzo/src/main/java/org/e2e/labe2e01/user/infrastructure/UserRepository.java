package org.e2e.labe2e01.user.infrastructure;

import org.e2e.labe2e01.user.domain.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends BaseUserRepository<User> {}

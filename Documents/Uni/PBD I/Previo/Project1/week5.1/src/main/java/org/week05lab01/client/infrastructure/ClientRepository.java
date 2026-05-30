package org.week05lab01.client.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;
import org.week05lab01.client.domain.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {

}

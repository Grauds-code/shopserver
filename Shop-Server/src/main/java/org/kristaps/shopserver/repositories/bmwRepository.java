package org.kristaps.shopserver.repositories;

import org.kristaps.shopserver.models.bmwModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface bmwRepository extends JpaRepository<bmwModel, Long> {

}

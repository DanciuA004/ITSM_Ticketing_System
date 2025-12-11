package BackEnd;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interface for repository that links to roles table, functions can be used to query table.
 */
public interface RoleRepository extends JpaRepository<RolesEntity,Long>{
}

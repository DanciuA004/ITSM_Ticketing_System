package BackEnd;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;

/**
 * Roles Entity Class, outlining the attributes of a role and their mapping to the columns in the database.
 */
@Entity
@Table(name = "roles", schema = "roles")
public class RolesEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  public Integer id;

  @Column(name="role_name")
  private String name;
  
  public String getName() {
    return name;
  }
}

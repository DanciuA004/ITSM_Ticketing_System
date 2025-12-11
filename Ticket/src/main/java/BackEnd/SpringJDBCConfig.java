package BackEnd;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

/**
 * Configuration of datasource by SpringBoot JDBC.
 */
@Configuration
public class SpringJDBCConfig {
    private final DataSource database;

    public SpringJDBCConfig (DataSource dataSource) {
        this.database = dataSource;
    }
    
    @Bean
    public NamedParameterJdbcTemplate namedParameterJdbcTemplate() {
        return new NamedParameterJdbcTemplate(this.database);
    }
}

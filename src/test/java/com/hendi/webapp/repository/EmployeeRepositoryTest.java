package com.hendi.webapp.repository;

import com.hendi.webapp.domain.Employee;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Created by IntelliJ IDEA.
 * Project : HikariCP
 * User: hendisantika
 * Email: hendisantika@gmail.com
 * Telegram : @hendisantika34
 * Link : s.id/hendisantika
 * Date: 12/12/26
 * Time: 22.20
 */
@DataJpaTest(properties = {
        "spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect",
        "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private DataSource ds;

    @Test
    void testInsert() {
        Employee e = new Employee();
        e.setEmpName("Momochi Zabuza");
        e.setEmpDesignation("Rogue Ninja");
        e.setEmpSalary(212.212F);
        Employee saved = employeeRepository.save(e);
        entityManager.flush();
        assertNotNull(saved.getId());

        String sql = "select count(*) as jumlah "
                + "from employee "
                + "where emp_name = 'Momochi Zabuza'";

        Long jumlah = new JdbcTemplate(ds).queryForObject(sql, Long.class);
        assertEquals(1L, jumlah);
    }

    @Test
    @Disabled("Depends on seed data from exampledb.sql")
    void testHitung() {
        assertEquals(3L, employeeRepository.count());
    }
}

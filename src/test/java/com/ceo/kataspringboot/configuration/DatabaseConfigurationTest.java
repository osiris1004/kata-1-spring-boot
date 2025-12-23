package com.ceo.kataspringboot.configuration;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateProperties;
import org.springframework.boot.autoconfigure.orm.jpa.JpaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import javax.sql.DataSource;

@Configuration
@EntityScan(basePackages = {"com.ceo.kataspringboot.entities"})
@EnableJpaRepositories(basePackages = {"com.ceo.kataspringboot.repositories"})
public class DatabaseConfigurationTest {
    @Bean
    public DataSource dataSource() {
        return new HikariDataSource(config());
    }

    private HikariConfig config() {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:h2:mem:test");
        config.setUsername("test");

        return config;
    }

    @Bean
    public JpaProperties jpaProperties() {
        var p = new JpaProperties();
        p.setShowSql(true);
        p.setGenerateDdl(true);

        return p;
    }

    @Bean
    public HibernateProperties hibernateProperties() {
        var p = new HibernateProperties();

        p.setDdlAuto("none");

        return p;
    }
}

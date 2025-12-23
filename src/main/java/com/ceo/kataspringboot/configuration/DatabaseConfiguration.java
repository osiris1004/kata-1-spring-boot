package com.ceo.kataspringboot.configuration;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateProperties;
import org.springframework.boot.autoconfigure.orm.jpa.JpaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
@EntityScan(basePackages = {"com.ceo.kataspringboot"})
@EnableJpaRepositories(basePackages = {"com.ceo.kataspringboot"})
public class DatabaseConfiguration {
    @Bean
    public DataSource dataSource() {
        return new HikariDataSource(config());
    }

    private HikariConfig config() {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mariadb://localhost:3306/test");
        config.setUsername("test");
        config.setPassword("test");

        return config;
    }

    @Bean
    public JpaProperties jpaProperties() {
        var p = new JpaProperties();
        p.setShowSql(true);
        return p;
    }

    @Bean
    public HibernateProperties hibernateProperties() {
        var p = new HibernateProperties();

        p.setDdlAuto("none");

        return p;
    }

    @Bean
    @DependsOn("dataSource")
    public PlatformTransactionManager transactionManager(DataSource dataSource) {
        var transactionManager = new JpaTransactionManager();

        transactionManager.setDataSource(dataSource);

        return transactionManager;
    }
}

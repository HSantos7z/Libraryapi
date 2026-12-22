package io.github.cursodsousa.libraryapi.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

// Configura manualmente um banco de dados

@Configuration
public class DatabaseConfiguration {


    // Lê as informações do application.yml usando a anotação @Value,
    // como url, username e password do banco de dados
    @Value("${spring.datasource.url}")
    String url;
    @Value("${spring.datasource.username}")
    String username;
    @Value("${spring.datasource.password}")
    String password;
    @Value("${spring.datasource.driver-class-name}")
    String driver;

    //DataSource é uma alternativa simples de configuração de conexão
    // @Bean desativado, usarei o hikari
    public DataSource dataSource(){
        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setUrl(url);
        ds.setUsername(username);
        ds.setPassword(password);
        ds.setDriverClassName(driver);

        return ds;
    }

    // Hikari é um gerenciador de conexão, chamado de pool.
    // Pool reutiliza conexões em vez de abrir uma nova para cada operação.
    @Bean
    public DataSource hikariDataSource(){
        HikariConfig config = new HikariConfig();
        config.setUsername(username);
        config.setPassword(password);
        config.setDriverClassName(driver);
        config.setJdbcUrl(url);

        config.setMaximumPoolSize(10); // maximo de conexão
        config.setMinimumIdle(1); // minimo de conexão
        config.setPoolName("library-db-pool");
        config.setMaxLifetime(600000); // em ms, 10min
        config.setConnectionTimeout(100000); // tempo para conseguir uma conexão
        config.setConnectionTestQuery("select 1"); // teste de banco

        return new HikariDataSource(config);
    }
}

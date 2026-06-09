package com.pluralsight.repository;

import com.pluralsight.Main;
import com.pluralsight.models.City;
import org.apache.commons.dbcp2.BasicDataSource;
import org.junit.jupiter.api.Test;

import javax.sql.DataSource;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

class MySqlCitiesDaoTest {

    @org.junit.jupiter.api.Test
    void getCityById() {
    }

    @org.junit.jupiter.api.Test
    void getCitiesByCountry() {
    }

    @Test
    void getCitiesByState() {
        try (FileInputStream stream = new FileInputStream("src/main/resources/config.properties"))
        {
            // first get the variables from the properties file
            Properties properties = new Properties();
            properties.load(stream);

            String connectionString = properties.getProperty("db.connectionString");
            String username = properties.getProperty("db.username");
            String password = properties.getProperty("db.password");

            // build a BasicDataSource object
            BasicDataSource dataSource = new BasicDataSource();
            dataSource.setUrl(connectionString);
            dataSource.setUsername(username);
            dataSource.setPassword(password);
            CitiesDao mysqlDao = new MySqlCitiesDao(dataSource);

            List<City> cities =  mysqlDao.getCitiesByState("Washington");
            assertNotNull(cities);
            assertEquals(5, cities.size());



        }
        catch (IOException e)
        {
        }

    }
}
package com.pluralsight.services;

import com.pluralsight.models.City;
import com.pluralsight.repository.CitiesDao;

import java.util.ArrayList;
import java.util.List;

public class MySQLCityService implements CityService
{
    CitiesDao cityDao;

    public MySQLCityService(CitiesDao citiesDao)
    {
        this.cityDao = citiesDao;
    }

    @Override
    public City findById(int id)
    {
        if (id < 0 ){
            return new City();
        }

        var result = cityDao.getCityById(id);
        return result;
    }

    @Override
    public List<City> searchByCountry(String country)
    {
        // user input validation

        var result = cityDao.getCitiesByCountry(country);

        return result;//.stream().limit(20).toList();
    }

    @Override
    public List<City> searchByState(String state)
    {
        if (state.isEmpty()){
            return new ArrayList<>();
        }

        var result = cityDao.getCitiesByState(state);
        return result;
    }
}

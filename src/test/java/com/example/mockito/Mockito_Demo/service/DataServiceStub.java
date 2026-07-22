package com.example.mockito.Mockito_Demo.service;

public class DataServiceStub implements DataService
{

    @Override
    public int[] retriveAllData()
    {
        return new int[]{25, 5,30};
    }
}

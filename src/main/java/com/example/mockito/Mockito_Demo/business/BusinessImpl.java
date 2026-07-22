package com.example.mockito.Mockito_Demo.business;

import com.example.mockito.Mockito_Demo.service.DataService;

public class BusinessImpl {

    private DataService dataService;

    public BusinessImpl(DataService dataService)
    {

        this.dataService = dataService;
    }

    public BusinessImpl() {

    }

    public int findTheFretestfromAllData() {
        int[] data = dataService.retriveAllData();

        int gretestValue = Integer.MIN_VALUE;

        for (int value : data) {

            if (value > gretestValue) {
                gretestValue = value;

            }


        }

        return gretestValue;

    }


}

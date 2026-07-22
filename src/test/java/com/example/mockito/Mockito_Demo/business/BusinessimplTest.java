package com.example.mockito.Mockito_Demo.business;

import com.example.mockito.Mockito_Demo.service.DataServiceStub;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BusinessimplTest {


    @Test
    void test() {

        DataServiceStub dataServiceStub = new DataServiceStub();
        BusinessImpl business = new BusinessImpl(dataServiceStub);
        int result = business.findTheFretestfromAllData();
        assertEquals(30,result);

    }

}

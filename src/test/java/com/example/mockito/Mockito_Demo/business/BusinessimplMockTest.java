package com.example.mockito.Mockito_Demo.business;

import com.example.mockito.Mockito_Demo.service.DataService;
import com.example.mockito.Mockito_Demo.service.DataServiceStub;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import static org.mockito.Mockito.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BusinessimplMockTest {


    @Test
    void test() {

       // DataServiceStub dataServiceStub = new DataServiceStub();
        DataService  dataServicemock = mock(DataService.class);
        when(dataServicemock.retriveAllData()).thenReturn( new int[]{25, 5,30});
        BusinessImpl business = new BusinessImpl(dataServicemock);
        int result = business.findTheFretestfromAllData();
        assertEquals(30,result);

    }

}

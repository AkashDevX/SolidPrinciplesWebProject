package org.main.command;

import org.junit.Before;
import org.junit.Test;
import org.main.billing.Item;
import org.main.facade.StoreFacade;

import static org.junit.Assert.assertEquals;

public class AddItemCommandTest {
    private StoreFacade storeFacade;

    @Before
    public void setUp() {
        storeFacade = new StoreFacade();
    }



}

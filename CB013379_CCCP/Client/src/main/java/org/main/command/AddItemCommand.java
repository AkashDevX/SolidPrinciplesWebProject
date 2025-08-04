package org.main.command;

import org.main.billing.Item;
import org.main.facade.StoreFacade;

public class AddItemCommand {
    private StoreFacade storeFacade;
    private Item item;

    public AddItemCommand(StoreFacade storeFacade, Item item) {
        this.storeFacade = storeFacade;
        this.item = item;
    }

    public void execute() {
        storeFacade.addItem(item);
    }
}

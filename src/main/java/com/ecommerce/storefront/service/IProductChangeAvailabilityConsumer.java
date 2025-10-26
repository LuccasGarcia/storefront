package com.ecommerce.storefront.service;

import com.ecommerce.storefront.dto.StockStatusMessage;

public interface IProductChangeAvailabilityConsumer {

    void receive(final StockStatusMessage message);
}

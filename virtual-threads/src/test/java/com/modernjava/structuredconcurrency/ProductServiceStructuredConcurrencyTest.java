package com.modernjava.structuredconcurrency;

import com.modernjava.domain.Product;
import com.modernjava.service.DeliveryService;
import com.modernjava.service.ProductInfoService;
import com.modernjava.service.ReviewService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import static com.modernjava.util.LoggerUtil.log;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceStructuredConcurrencyTest {

    /*
    ProductInfoService productInfoService = Mockito.spy(ProductInfoService.class);
    ReviewService reviewService = Mockito.spy(ReviewService.class);
     DeliveryService deliveryService = Mockito.spy(DeliveryService.class);

    ProductServiceStructuredConcurrency productServiceStructuredConcurrency
            = new ProductServiceStructuredConcurrency(productInfoService, reviewService, deliveryService);
    */
    @Spy
    ProductInfoService productInfoService;

    @Spy
    ReviewService reviewService;

    @Spy
    DeliveryService deliveryService;

    @InjectMocks
    ProductServiceStructuredConcurrency productServiceStructuredConcurrency;

    @Test
    void retrieveProductDetails() {
        var product = productServiceStructuredConcurrency.retrieveProductDetails("ABC123");
        assertNotNull(product);
        assertNotNull(product.productInfo());
        assertNotNull(product.reviews());


    }

    @Test
    void retrieveProductDetails_Exception() {
        when(reviewService.retrieveReviews(anyString()))
                .thenThrow(new RuntimeException("Exception occurred in Review Service"));
        var exception = assertThrows(RuntimeException.class, ()-> productServiceStructuredConcurrency.retrieveProductDetails("ABC123"));
    assertTrue(exception.getMessage().contains("Exception occurred in Review Service"));
    }

    @Test
    void retrieveProductInfo_multiplesources() {
        var productInfo = productInfoService.retrieveProductInfo_multiplesources("ABC123");
        assertNotNull(productInfo);
        log("Product Info is " + productInfo);
    }

    @Test
    void retrieveProductInfo_multiplesources_exception() {
        when(productInfoService.retrieveProductInfo(anyString()))
                .thenThrow(new RuntimeException("Exception occurred in retrieveProductInfo"));

        when(productInfoService.retrieveProductInfoV2(anyString()))
                .thenThrow(new RuntimeException("Exception occurred in retrieveProductInfoV2"));

//        when(productInfoService.retrieveProductInfoV3(anyString()))
//                .thenThrow(new RuntimeException("Exception occurred in retrieveProductInfoV3"));
//
        var exception = assertThrows(RuntimeException.class, ()-> productInfoService.retrieveProductInfo_multiplesources("ABC123"));
        assertTrue(exception.getMessage().contains("Exception occurred in retrieveProductInfo"));
    }

    @Test
    void retrieveProductDetailsV2() {
        var productV2 = productServiceStructuredConcurrency.retrieveProductDetailsV2("ABC123");
        assertNotNull(productV2);
        assertNotNull(productV2.productInfo());
        assertNotNull(productV2.reviews());
        assertNotNull(productV2.deliveryDetails());
    }

    @Test
    void retrieveProductDetailsHttp() {
        var productV2 = productServiceStructuredConcurrency.retrieveProductDetailsHttp("ABC123");
        assertNotNull(productV2);
        assertNotNull(productV2.productInfo());
        assertNotNull(productV2.reviews());
        assertNotNull(productV2.deliveryDetails());
    }

}
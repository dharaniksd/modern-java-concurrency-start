package com.modernjava.structuredconcurrency;


import com.modernjava.domain.Product;
import com.modernjava.domain.ProductInfo;
import com.modernjava.domain.ProductV2;
import com.modernjava.domain.Reviews;
import com.modernjava.service.DeliveryService;
import com.modernjava.service.ProductInfoService;
import com.modernjava.service.ReviewService;

import java.util.concurrent.StructuredTaskScope;


public class ProductServiceStructuredConcurrency {

    private final ProductInfoService productInfoService;
    private final ReviewService reviewService;
    private final DeliveryService deliveryService;

    public ProductServiceStructuredConcurrency(ProductInfoService productInfoService, ReviewService reviewService, DeliveryService deliveryService) {
        this.productInfoService = productInfoService;
        this.reviewService = reviewService;
        this.deliveryService = deliveryService;
    }




    public Product retrieveProductDetails(String productId) {

        try(var scope = new StructuredTaskScope.ShutdownOnFailure()) {
            var productInfoFuture = scope.fork(() -> productInfoService.retrieveProductInfo(productId));
            var reviewFuture = scope.fork(() -> reviewService.retrieveReviews(productId));
            //var deliveryFuture = scope.fork(() -> deliveryService.retrieveDeliveryDetails(productId));

            scope.join().throwIfFailed(); // Join both tasks
//            scope.throwIfFailed(); // Propagate exceptions

            var productInfo = productInfoFuture.get();
            var review  = reviewFuture.get();
            //var delivery : DeliveryDetails = deliveryFuture.get();


            return new Product(productId, productInfo, review);
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public ProductV2 retrieveProductDetailsV2(String productId) {

        try(var scope = new StructuredTaskScope.ShutdownOnFailure()) {
            var productInfoFuture = scope.fork(() -> productInfoService.retrieveProductInfo(productId));
            var reviewFuture = scope.fork(() -> reviewService.retrieveReviews(productId));
            //var deliveryFuture = scope.fork(() -> deliveryService.retrieveDeliveryDetails(productId));

            scope.join().throwIfFailed(); // Join both tasks
//            scope.throwIfFailed(); // Propagate exceptions

            var productInfo = productInfoFuture.get();
            var review  = reviewFuture.get();
            //var delivery : DeliveryDetails = deliveryFuture.get();

            var deliveryFuture = scope.fork(() -> deliveryService.retrieveDeliveryInfo(productInfo));
            scope.join().throwIfFailed();

            return new ProductV2(productId, productInfo, review, deliveryFuture.get());
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public ProductV2 retrieveProductDetailsHttp(String productId) {

        try(var scope = new StructuredTaskScope.ShutdownOnFailure()) {
            var productInfoFuture = scope.fork(() -> productInfoService.retrieveProductInfoHttp(productId));
            var reviewFuture = scope.fork(() -> reviewService.retrieveReviewsHttp(productId));
            //var deliveryFuture = scope.fork(() -> deliveryService.retrieveDeliveryDetails(productId));

            scope.join().throwIfFailed(); // Join both tasks
//            scope.throwIfFailed(); // Propagate exceptions

            var productInfo = productInfoFuture.get();
            var review  = reviewFuture.get();
            //var delivery : DeliveryDetails = deliveryFuture.get();

            var deliveryFuture = scope.fork(() -> deliveryService.retrieveDeliveryInfoHttp(productInfo));
            scope.join().throwIfFailed();

            return new ProductV2(productId, productInfo, review, deliveryFuture.get());
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}

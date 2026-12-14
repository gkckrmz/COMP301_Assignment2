
package com.example.product.client;

import com.example.product.Product;
import com.example.product.ProductListRequest;
import com.example.product.ProductListResponse;
import com.example.product.ProductRequest;
import com.example.product.ProductServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;

public class ProductClient {

    public static final String HOST = "localhost";
    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {
        ManagedChannel channel = ManagedChannelBuilder.forAddress(HOST, PORT)
                .usePlaintext()
                .build();

        try {
            ProductServiceGrpc.ProductServiceBlockingStub stub =
                    ProductServiceGrpc.newBlockingStub(channel);

            System.out.println("=== GetProduct (Mevcut ID'ler) ===");
            int[] ids = {1, 3, 7};
            for (int id : ids) {
                Product product = stub.getProduct(ProductRequest.newBuilder().setProductId(id).build());
                System.out.println(product);
            }

            System.out.println("=== GetAvailableProducts ===");
            ProductListResponse available = stub.getAvailableProducts(ProductListRequest.newBuilder().build());
            for (Product product : available.getProductsList()) {
                System.out.println(product.getProductId() + " - " + product.getName() + " ($" + product.getPrice() + ", Rating: " + product.getRating() + ")");
            }

            System.out.println("=== GetProduct (Olmayan ID -> NOT_FOUND) ===");
            try {
                stub.getProduct(ProductRequest.newBuilder().setProductId(999).build());
            } catch (StatusRuntimeException e) {
                System.out.println("Beklenen durum kodu: " + e.getStatus().getCode()
                        + " | Açıklama: " + e.getStatus().getDescription());
            }

            System.out.println("=== GetProduct (2s Deadline) ===");
            try {
                Product product = stub.withDeadlineAfter(2, TimeUnit.SECONDS)
                        .getProduct(ProductRequest.newBuilder().setProductId(1).build());
                System.out.println("Deadline içinde tamamlandı: " + product.getName());
            } catch (StatusRuntimeException e) {
                if (e.getStatus().getCode() == Status.Code.DEADLINE_EXCEEDED) {
                    System.out.println("Deadline aşıldı (DEADLINE_EXCEEDED): " + e.getStatus());
                } else {
                    System.out.println("RPC hatası: " + e.getStatus());
                }
            }

            System.out.println("=== StreamProducts ===");
            Iterator<Product> productStream = stub.streamProducts(ProductListRequest.newBuilder().build());
            while (productStream.hasNext()) {
                Product p = productStream.next();
                System.out.println("Stream ile gelen: " + p.getProductId() + " - " + p.getName() + " (Rating: " + p.getRating() + ")");
            }

            System.out.println("=== Serialization Test ===");
            ProductRequest req = ProductRequest.newBuilder()
                    .setProductId(150)
                    .build();
            byte[] data = req.toByteArray();
            System.out.print("Hex output: ");
            for (byte value : data) {
                System.out.printf("%02X ", value & 0xFF);
            }
            System.out.println();

            ProductRequest decoded = ProductRequest.parseFrom(data);
            System.out.println("Decoded productId: " + decoded.getProductId());

        } finally {
            channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
        }
    }
}

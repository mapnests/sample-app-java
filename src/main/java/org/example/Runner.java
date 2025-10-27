package org.example;

import com.technonext.network.TNMapSDK;
import com.technonext.network.data.ApiError;
import com.technonext.network.model.*;

import java.util.Arrays;
import java.util.List;


public class Runner {
    private static String KEY_API_KEY = "";
    private static String KEY_PACKAGE_NAME = "";
    private static int TOTAL_API_CALL = 1;
    private static int WAITING_TIME = 3000;

    public static void main(String[] args) {


        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testNetworkCallDistanceMatrix();
            wait3000Secound(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testNetworkCallDistanceMatrixDetails();
            wait3000Secound(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testNetworkGeocode();
            wait3000Secound(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testReverseGeocode();
            wait3000Secound(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testSearch();
            wait3000Secound(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testSearchV2();
            wait3000Secound(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testSearchWithBbox();
            wait3000Secound(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testSearchByPlaceID();
            wait3000Secound(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testSearchByRadius();
            wait3000Secound(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testReverseV2();
            wait3000Secound(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testPairWiseRouteSummary();
            wait3000Secound(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testMultiSourceSummary();
            wait3000Secound(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testMultiStopPoints();
            wait3000Secound(WAITING_TIME);
        }
        System.out.println();
    }

    private static void wait3000Secound(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private static void testReverseGeocode() {

        new Thread(() -> {
            long startTime = System.currentTimeMillis();
            TNMapSDK sdk = TNMapSDK.getInstance(KEY_API_KEY, KEY_PACKAGE_NAME);

            sdk.reversegeocode(
                    23.8100337, 90.4164449, "en",
                    new TNMapSDK.ResponseCallback<String>() {
                        @Override
                        public void onSuccess(String response) {
                            System.out.println("[" + (System.currentTimeMillis() - startTime) + "ms] reversegeocode: " + response);

                        }

                        @Override
                        public void onError(ApiError error) {
                            System.out.println("[" + (System.currentTimeMillis() - startTime) + "ms] Error: " + error);

                        }

                    }
            );
        }).start();

    }

    private static void testReverseV2() {
        new Thread(() -> {
            long startTime = System.currentTimeMillis();

            TNMapSDK sdk = TNMapSDK.getInstance(KEY_API_KEY, KEY_PACKAGE_NAME);

            // Build the reverse geocode request
            ReverseV2Request request = new ReverseV2Request.Builder(23.79867525253043, 90.43492635249602)
                    .acceptLanguage("en")  // optional
                    .radius("5km")         // optional
                    .page(1)               // optional
                    .limit(10)             // optional
                    .build();

            // Call reverseGeocodeV2 with callback
            sdk.reverseV2(request, new TNMapSDK.ResponseCallback<String>() {
                @Override
                public void onSuccess(String response) {
                    long duration = System.currentTimeMillis() - startTime;
                    System.out.println("[" + duration + "ms] ReverseGeocodeV2 response received:");
                    System.out.println(response);
                }

                @Override
                public void onError(ApiError error) {
                    System.out.println("ReverseGeocodeV2 error: " + error.getMessage());
                }
            });
        }).start();
    }


    private static void testNetworkCallDistanceMatrix() {
        new Thread(() -> {
            long startTime = System.currentTimeMillis();
            TNMapSDK sdk = TNMapSDK.getInstance(KEY_API_KEY, KEY_PACKAGE_NAME);

            sdk.getDistanceMatrix(
                    23.8100337, 90.4164449,
                    23.8029085, 90.422608,
                    "walking",
                    new TNMapSDK.ResponseCallback<String>() {
                        @Override
                        public void onSuccess(String response) {
                            System.out.println("[" + (System.currentTimeMillis() - startTime) + "ms] Distance matrix response: " + response);
                        }

                        @Override
                        public void onError(ApiError error) {
                            System.out.println("[" + (System.currentTimeMillis() - startTime) + "ms] Error: " + error);

                        }

                    }
            );
        }).start();
    }

    private static void testNetworkGeocode() {
        new Thread(() -> {
            long startTime = System.currentTimeMillis();
            TNMapSDK sdk = TNMapSDK.getInstance(KEY_API_KEY, KEY_PACKAGE_NAME);

            String query = "Uttara Bangladesh";
            String language = "en";
            int limit = 5;

            sdk.geocode(query, language, limit,
                    new TNMapSDK.ResponseCallback<String>() {
                        @Override
                        public void onSuccess(String response) {

                            long duration = System.currentTimeMillis() - startTime;
                            System.out.println("[" + duration + "ms] geocode response received:");
                            System.out.println(response);
                        }

                        @Override
                        public void onError(ApiError error) {
                            System.out.println("error");

                        }


                    }
            );
        }).start();
    }

    private static void testNetworkCallDistanceMatrixDetails() {
        new Thread(() -> {
            long startTime = System.currentTimeMillis();
            TNMapSDK sdk = TNMapSDK.getInstance(KEY_API_KEY, KEY_PACKAGE_NAME);
            sdk.getDistanceMatrixDetails(
                    23.8100337, 90.4164449,
                    23.8029085, 90.422608,
                    "walking",
                    new TNMapSDK.ResponseCallback<String>() {
                        @Override
                        public void onSuccess(String response) {
                            System.out.println("[" + (System.currentTimeMillis() - startTime) + "ms] Distance matrix details response: " + response);
                        }

                        @Override
                        public void onError(ApiError error) {
                            System.err.println("[" + (System.currentTimeMillis() - startTime) + "ms] Error: " + error);
                        }
                    }
            );
        }).start();
    }

    private static void testSearch() {
        new Thread(() -> {
            long startTime = System.currentTimeMillis();
            TNMapSDK sdk = TNMapSDK.getInstance(KEY_API_KEY, KEY_PACKAGE_NAME);

            String query = "Uttara bangladesh";

            sdk.search(query, new TNMapSDK.ResponseCallback<String>() {
                        @Override
                        public void onSuccess(String response) {

                            long duration = System.currentTimeMillis() - startTime;
                            System.out.println("[" + duration + "ms] Search response received:");
                            System.out.println(response);
                        }

                        @Override
                        public void onError(ApiError error) {
                            System.out.println("error");

                        }


                    }
            );
        }).start();
    }

    private static void testSearchV2() {
        new Thread(() -> {
            long startTime = System.currentTimeMillis();

            TNMapSDK sdk = TNMapSDK.getInstance(KEY_API_KEY, KEY_PACKAGE_NAME);

            SearchV2Request request = new SearchV2Request.Builder("Uttara bangladesh 23434")
                    .acceptLanguage("en")
                    .page(1)
                    .limit(10)
                    .build();

            sdk.searchV2(request, new TNMapSDK.ResponseCallback<String>() {
                @Override
                public void onSuccess(String response) {
                    long duration = System.currentTimeMillis() - startTime;
                    System.out.println("[" + duration + "ms] SearchV2 response received:");
                    System.out.println(response);
                }

                @Override
                public void onError(ApiError error) {
                    System.out.println("SearchV2 error: " + error.getMessage());
                }
            });
        }).start();
    }

    private static void testSearchWithBbox() {
        new Thread(() -> {
            long startTime = System.currentTimeMillis();

            TNMapSDK sdk = TNMapSDK.getInstance(KEY_API_KEY, KEY_PACKAGE_NAME);

            SearchWithBboxRequest request = new SearchWithBboxRequest.Builder("Uttara bangladesh 23434")
                    .acceptLanguage("en")
                    .page(1)
                    .limit(10)
                    .topLeft(23.8103, 90.4125)       // example: Dhaka north-west
                    .bottomRight(23.7000, 90.5000)   // example: Dhaka south-east
                    .build();

            sdk.searchWithBbox(request, new TNMapSDK.ResponseCallback<String>() {
                @Override
                public void onSuccess(String response) {
                    long duration = System.currentTimeMillis() - startTime;
                    System.out.println("[" + duration + "ms] searchWithBbox response received:");
                    System.out.println(response);
                }

                @Override
                public void onError(ApiError error) {
                    System.out.println("searchWithBbox error: " + error.getMessage());
                }
            });
        }).start();
    }

    private static void testSearchByPlaceID() {
        new Thread(() -> {
            long startTime = System.currentTimeMillis();

            TNMapSDK sdk = TNMapSDK.getInstance(KEY_API_KEY, KEY_PACKAGE_NAME);

            // Build request using Builder pattern
            SearchByPlaceIDRequest request = new SearchByPlaceIDRequest.Builder("ChIJ3XRwXtDFVTcRxwCfBAOIxdE")
                    .build();

            sdk.searchByPlaceID(request, new TNMapSDK.ResponseCallback<String>() {
                @Override
                public void onSuccess(String response) {
                    long duration = System.currentTimeMillis() - startTime;
                    System.out.println("[" + duration + "ms] SearchByPlaceID response received:");
                    System.out.println(response);
                }

                @Override
                public void onError(ApiError error) {
                    System.out.println("SearchByPlaceID error: " + error.getMessage());
                }
            });
        }).start();
    }

    private static void testSearchByRadius() {
        new Thread(() -> {
            long startTime = System.currentTimeMillis();

            TNMapSDK sdk = TNMapSDK.getInstance(KEY_API_KEY, KEY_PACKAGE_NAME);

            // Build request using Builder pattern
            SearchByRadiusRequest request = new SearchByRadiusRequest.Builder("restaurant")
                    .acceptLanguage("en")
                    .lat(23.800027812177348)
                    .lon(90.42649696825707)
                    .radius(50000)
                    .page(1)
                    .limit(10)
                    .build();

            sdk.searchByRadius(request, new TNMapSDK.ResponseCallback<String>() {
                @Override
                public void onSuccess(String response) {
                    long duration = System.currentTimeMillis() - startTime;
                    System.out.println("[" + duration + "ms] SearchByRadius response received:");
                    System.out.println(response);
                }

                @Override
                public void onError(ApiError error) {
                    System.out.println("SearchByRadius error: " + error.getMessage());
                }
            });
        }).start();
    }


    private static void testPairWiseRouteSummary() {
        new Thread(() -> {
            long startTime = System.currentTimeMillis();
            TNMapSDK sdk = TNMapSDK.getInstance(KEY_API_KEY, KEY_PACKAGE_NAME);

            String query = "{\"pairs\":[{\"id\":1,\"src\":{\"lat\":23.8113,\"lon\":90.4135},\"dest\":{\"lat\":23.7815,\"lon\":90.4123},\"mode\":\"bicycle\"},{\"id\":2,\"src\":{\"lat\":23.8123,\"lon\":90.4145},\"dest\":{\"lat\":23.7825,\"lon\":90.4133},\"mode\":\"bicycle\"},{\"id\":3,\"src\":{\"lat\":23.8133,\"lon\":90.4155},\"dest\":{\"lat\":23.7835,\"lon\":90.4143},\"mode\":\"bicycle\"}]}";

            sdk.pairWiseRouteSummary(query, new TNMapSDK.ResponseCallback<String>() {
                        @Override
                        public void onSuccess(String response) {

                            long duration = System.currentTimeMillis() - startTime;
                            System.out.println("[" + duration + "ms]  pairWiseRouteSummary:");
                            System.out.println(response);
                        }

                        @Override
                        public void onError(ApiError error) {
                            System.out.println("error");

                        }


                    }
            );
        }).start();
    }

    private static void testMultiSourceSummary() {
        new Thread(() -> {
            long startTime = System.currentTimeMillis();
            TNMapSDK sdk = TNMapSDK.getInstance(KEY_API_KEY, KEY_PACKAGE_NAME);

            String query = "{\"sources\":[{\"id\":1,\"lat\":23.7805733,\"lon\":90.2792399,\"mode\":\"car\"},{\"id\":2,\"lat\":23.75,\"lon\":90.36,\"mode\":\"car\"},{\"id\":3,\"lat\":23.7,\"lon\":90.42,\"mode\":\"car\"},{\"id\":4,\"lat\":23.7654321,\"lon\":90.3456789,\"mode\":\"car\"},{\"id\":5,\"lat\":23.7123456,\"lon\":90.3765432,\"mode\":\"car\"}],\"destination\":{\"lat\":23.810332,\"lon\":90.412518}}";

            sdk.multiSourceSummary(query, new TNMapSDK.ResponseCallback<String>() {
                        @Override
                        public void onSuccess(String response) {

                            long duration = System.currentTimeMillis() - startTime;
                            System.out.println("[" + duration + "ms]  multiSourceSummary:");
                            System.out.println(response);
                        }

                        @Override
                        public void onError(ApiError error) {
                            System.out.println("error");

                        }


                    }
            );
        }).start();
    }

    private static void testMultiStopPoints() {
        new Thread(() -> {
            long startTime = System.currentTimeMillis();

            TNMapSDK sdk = TNMapSDK.getInstance(KEY_API_KEY, KEY_PACKAGE_NAME);

            List<MultiStopPointsRequest.StopPoint> stops = Arrays.asList(
                    new MultiStopPointsRequest.StopPoint(1, 23.81038738311683, 90.36203008256733),
                    new MultiStopPointsRequest.StopPoint(2, 23.798308134287165, 90.43522641639149)
            );

            MultiStopPointsRequest request = new MultiStopPointsRequest(
                    23.809973415982903,
                    90.35697149649764,
                    stops,
                    "bicycle"
            );

            sdk.multiStopPoints(request, new TNMapSDK.ResponseCallback<String>() {
                @Override
                public void onSuccess(String response) {
                    long duration = System.currentTimeMillis() - startTime;
                    System.out.println("[" + duration + "ms] MultiStopPoints response received:");
                    System.out.println(response);
                }

                @Override
                public void onError(ApiError error) {
                    System.out.println("MultiStopPoints error: " + error.getMessage());
                }
            });
        }).start();
    }


}
# TNMaps SDK Documentation (v4.0.0)

## API Registration & Authentication

### Step 1: Register for API Access

**Endpoint:** `https://console.mapnests.com/sign-up`

- Create an account and register for API access.

### Step 2: Login to Dashboard

**Endpoint:** `https://mapnests.com/sign-in`

- Use your credentials to log in and manage your projects.

## Project Setup

### Step 1: Create a Project

1. Log in to the TNMaps Dashboard.
2. Navigate to the dashboard.
3. Go to the **Projects** section.
4. Click on **"Create Project"**.
5. Provide a **Project Name** and **Project Description**.
6. After project creation, go to the **details section**.
7. In the **Android Section**, add your **Package Name** and **SHA256 fingerprint**.
8. Once successfully created, you will receive an **API Key**.

### Step 2: Add SDK to Your Project

- Copy `mapnests-v4.0.0.jar` to your project's `libs` folder.

### Step 3: Add Dependencies

Add the following dependencies to your `build.gradle` file:

```gradle
// Required dependencies
  implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar"))))
  implementation("com.google.code.gson:gson:2.10.1")

```

### Step 4: Configure Your Project

Replace placeholders with your actual **Package Name** and **API Key**:
Modify your project to include the API key and package name.


**Example (inside DistanceMatrixActivity):**

## Example Usage of TNMaps SDK

### Calculate Distance

```kotlin
private fun testNetworkCallDistanceMatrix() {
    Thread {
        val startTime = System.currentTimeMillis()
        val sdk = TNMapSDK.getInstance("APK_KEY", "PACKAGE_NAME")
        sdk.getDistanceMatrix(
            23.8100337, 90.4164449,
            23.8029085, 90.422608,
            "walking",
            object : ResponseCallback<DistanceMatrixResponse> {
                override fun onSuccess(response: DistanceMatrixResponse) {
                    println(response.data.distanceInMetres)
                    println(response.data.etaInSeconds)
                }

                override fun onError(error: ApiError) {
                    println(error.message)
                }
            }
        )
    }.start()
}
```

### Response for Distance Calculation

```json
{
  "status": true,
  "message": "Success",
  "data": {
    "distanceInMetres": 1397.1,
    "etaInSeconds": 446.5
  }
}
```

### geocode

```java 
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
```

### Response for Geocode

```json
{
  "data": [
    {
      "place_id": 472671,
      "lat": "23.8693275",
      "lon": "90.3926893",
      "category": "place",
      "type": "suburb",
      "place_rank": 19,
      "importance": 0.14667666666666662,
      "addresstype": "suburb",
      "name": "Uttara",
      "display_name": "Uttara, Dhaka, Dhaka Metropolitan, Dhaka District, Dhaka Division, 1231, Bangladesh"
    },
    {
      "place_id": 435084,
      "lat": "23.73929105",
      "lon": "90.40722897981641",
      "category": "building",
      "type": "residential",
      "place_rank": 30,
      "importance": 0.00000999999999995449,
      "addresstype": "building",
      "name": "Uttara (Oficers Quarter)",
      "display_name": "Uttara (Oficers Quarter), Petrol Pump Road, Kakrail, Segunbagicha, Dhaka, Dhaka Metropolitan, Dhaka District, Dhaka Division, 1000, Bangladesh"
    }
  ],
  "message": "Success",
  "status": true
}

```

### reverseGeocode
```java 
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
```

### Response for Reverse Geocode

```json
{
  "data": {
    "place_id": 659872,
    "lat": "23.80978865",
    "lon": "90.41657550074477",
    "category": "building",
    "type": "yes",
    "place_rank": 30,
    "importance": 0.00000999999999995449,
    "addresstype": "building",
    "name": "Imperial Kareem Tower",
    "display_name": "Imperial Kareem Tower, KA/70/3/B, Swapnil Road, Kalachandpur, Gulshan, Dhaka, Dhaka Metropolitan, Dhaka District, Dhaka Division, 1212, Bangladesh",
    "address": {
      "ISO3166-2-lvl4": "BD-C",
      "ISO3166-2-lvl5": "BD-13",
      "building": "Imperial Kareem Tower",
      "city": "Dhaka",
      "country": "Bangladesh",
      "country_code": "bd",
      "house_number": "KA/70/3/B",
      "municipality": "Dhaka Metropolitan",
      "postcode": "1212",
      "quarter": "Kalachandpur",
      "road": "Swapnil Road",
      "state": "Dhaka Division",
      "state_district": "Dhaka District",
      "suburb": "Gulshan"
    }
  },
  "message": "Success",
  "status": true
}
```

### getDistanceMatrixDetails

```java 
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
```

### Response for Distance Matrix Details

```json
{
"data": {
"routeResponse": {
"code": "Ok",
"message": "",
"data_version": "",
"routes": [
{
"distance": 1372.1,
"duration": 987.6,
"weight_name": "duration",
"weight": 987.6,
"geometry": "ukipCymzfP\\cCtAICaG_A}FvCuAwAaFxGYzOwApBYEg@|JuA",
"legs": [
{
"annotation": {

              },
              "distance": 1372.1,
              "duration": 987.6,
              "summary": "Kalachandpur Main Road, প্রগতি সরণী",
              "weight": 987.6,
              "steps": [
                {
                  "distance": 118.1,
                  "duration": 85,
                  "geometry": "ukipCymzfPFa@@_@@KPu@LGfAA",
                  "name": "Swapnil Road",
                  "mode": "walking",
                  "driving_side": "right",
                  "weight": 85,
                  "maneuver": {
                    "location": [
                      90.416451,
                      23.810033
                    ],
                    "bearing_before": 0,
                    "bearing_after": 105,
                    "type": "depart"
                  },
                  "intersections": [
                    {
                      "location": [
                        90.416451,
                        23.810033
                      ],
                      "bearings": [
                        105
                      ],
                      "entry": [
                        true
                      ],
                      "out": 0
                    },
                    {
                      "location": [
                        90.416617,
                        23.809993
                      ],
                      "bearings": [
                        90,
                        240,
                        285
                      ],
                      "entry": [
                        true,
                        true,
                        false
                      ],
                      "in": 2,
                      "out": 0
                    },
                    {
                      "location": [
                        90.416844,
                        23.809974
                      ],
                      "bearings": [
                        105,
                        270,
                        345
                      ],
                      "entry": [
                        true,
                        false,
                        true
                      ],
                      "in": 1,
                      "out": 0
                    }
                  ]
                },
                {
                  "distance": 364.4,
                  "duration": 262.2,
                  "geometry": "ahipCgrzfPB{@?s@ACCUAwBECEYGYEQI[E[QsAAOAWDONEvB{@HC",
                  "name": "",
                  "mode": "walking",
                  "driving_side": "right",
                  "weight": 262.2,
                  "maneuver": {
                    "location": [
                      90.417158,
                      23.80945
                    ],
                    "bearing_before": 177,
                    "bearing_after": 94,
                    "type": "turn",
                    "modifier": "left"
                  },
                  "intersections": [
                    {
                      "location": [
                        90.417158,
                        23.80945
                      ],
                      "bearings": [
                        0,
                        90,
                        180
                      ],
                      "entry": [
                        false,
                        true,
                        true
                      ],
                      "in": 0,
                      "out": 1
                    },
                    {
                      "location": [
                        90.417744,
                        23.809438
                      ],
                      "bearings": [
                        75,
                        255,
                        345
                      ],
                      "entry": [
                        true,
                        false,
                        true
                      ],
                      "in": 1,
                      "out": 0
                    },
                    {
                      "location": [
                        90.41785,
                        23.80946
                      ],
                      "bearings": [
                        90,
                        165,
                        255
                      ],
                      "entry": [
                        true,
                        true,
                        false
                      ],
                      "in": 2,
                      "out": 0
                    },
                    {
                      "location": [
                        90.418449,
                        23.809472
                      ],
                      "bearings": [
                        75,
                        165,
                        270
                      ],
                      "entry": [
                        true,
                        true,
                        false
                      ],
                      "in": 2,
                      "out": 0
                    },
                    {
                      "location": [
                        90.419096,
                        23.809682
                      ],
                      "bearings": [
                        75,
                        255,
                        345
                      ],
                      "entry": [
                        true,
                        false,
                        true
                      ],
                      "in": 1,
                      "out": 0
                    }
                  ]
                },
                {
                  "distance": 125.2,
                  "duration": 90.1,
                  "geometry": "meipC}d{fPa@_AUu@UeAIe@",
                  "name": "Kalachandpur Main Road",
                  "mode": "walking",
                  "driving_side": "right",
                  "weight": 90.1,
                  "maneuver": {
                    "location": [
                      90.420151,
                      23.80903
                    ],
                    "bearing_before": 154,
                    "bearing_after": 60,
                    "type": "end of road",
                    "modifier": "left"
                  },
                  "intersections": [
                    {
                      "location": [
                        90.420151,
                        23.80903
                      ],
                      "bearings": [
                        60,
                        240,
                        330
                      ],
                      "entry": [
                        true,
                        true,
                        false
                      ],
                      "in": 2,
                      "out": 0
                    },
                    {
                      "location": [
                        90.420472,
                        23.809195
                      ],
                      "bearings": [
                        60,
                        240,
                        330
                      ],
                      "entry": [
                        true,
                        false,
                        true
                      ],
                      "in": 1,
                      "out": 0
                    }
                  ]
                },
                {
                  "distance": 526.3,
                  "duration": 378.8,
                  "geometry": "ehipC_l{fPb@At@Cx@An@EtAKhAKdAK~AM|BSxAMrAOxASVE",
                  "name": "প্রগতি সরণী",
                  "mode": "walking",
                  "driving_side": "right",
                  "weight": 378.8,
                  "maneuver": {
                    "location": [
                      90.421278,
                      23.809471
                    ],
                    "bearing_before": 71,
                    "bearing_after": 175,
                    "type": "end of road",
                    "modifier": "right"
                  },
                  "intersections": [
                    {
                      "location": [
                        90.421278,
                        23.809471
                      ],
                      "bearings": [
                        0,
                        180,
                        255
                      ],
                      "entry": [
                        true,
                        true,
                        false
                      ],
                      "in": 2,
                      "out": 1
                    }
                  ]
                },
                {
                  "distance": 20.8,
                  "duration": 15,
                  "geometry": "}jhpCkp{fPEg@",
                  "name": "",
                  "mode": "walking",
                  "driving_side": "right",
                  "weight": 15,
                  "maneuver": {
                    "location": [
                      90.421975,
                      23.804787
                    ],
                    "bearing_before": 168,
                    "bearing_after": 78,
                    "type": "turn",
                    "modifier": "left"
                  },
                  "intersections": [
                    {
                      "location": [
                        90.421975,
                        23.804787
                      ],
                      "bearings": [
                        75,
                        165,
                        345
                      ],
                      "entry": [
                        true,
                        true,
                        false
                      ],
                      "in": 2,
                      "out": 0
                    }
                  ]
                },
                {
                  "distance": 217.2,
                  "duration": 156.4,
                  "geometry": "ckhpCsq{fP|JuA",
                  "name": "প্রগতি সরণী",
                  "mode": "walking",
                  "driving_side": "right",
                  "weight": 156.4,
                  "maneuver": {
                    "location": [
                      90.422176,
                      23.804821
                    ],
                    "bearing_before": 78,
                    "bearing_after": 167,
                    "type": "turn",
                    "modifier": "right"
                  },
                  "intersections": [
                    {
                      "location": [
                        90.422176,
                        23.804821
                      ],
                      "bearings": [
                        165,
                        255,
                        345
                      ],
                      "entry": [
                        true,
                        false,
                        true
                      ],
                      "in": 1,
                      "out": 0
                    }
                  ]
                },
                {
                  "distance": 0.2,
                  "duration": 0.1,
                  "geometry": "e_hpCit{fP",
                  "name": "প্রগতি সরণী",
                  "mode": "walking",
                  "driving_side": "right",
                  "weight": 0.1,
                  "maneuver": {
                    "location": [
                      90.422608,
                      23.802909
                    ],
                    "bearing_before": 167,
                    "bearing_after": 0,
                    "type": "arrive"
                  },
                  "intersections": [
                    {
                      "location": [
                        90.422608,
                        23.802909
                      ],
                      "bearings": [
                        345
                      ],
                      "entry": [
                        true
                      ],
                      "in": 0
                    }
                  ]
                }
              ]
            }
          ]
        }
      ],
      "waypoints": [
        {
          "name": "Swapnil Road",
          "location": [
            90.416451,
            23.810033
          ],
          "distance": 0.347524,
          "hint": "gTkXgIQ5F4AEAAAAfgAAADADAAAAAAAAKA0fP_7fi0Fr4eJCAAAAAAQAAAB-AAAAMAMAAAAAAAABAAAAQ6VjBfFPawFCpWMF7k9rAQcAjwbXDHS4"
        },
        {
          "name": "",
          "location": [
            90.42261,
            23.802909
          ],
          "distance": 0.110751,
          "hint": "ZEcAgLATGYABAAAAVQAAAAAAAAAAAAAACKxQPpIDPEEAAAAAAAAAAAEAAABVAAAAAAAAAAAAAAABAAAAUr1jBR00awFSvWMFHjRrAQAAXwXXDHS4"
        }
      ]
    }
},
"message": "Success",
"status": true
}

```

### Search

```java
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

```

### Response for Search

```json

{
  "data": [
    {
      "place_id": "ChIJ3XRwXtDFVTcRxwCfBAOIxdE",
      "lat": "23.8758547",
      "lon": "90.3795438",
      "addresstypes": [
        "political",
        "sublocality",
        "sublocality_level_1"
      ],
      "display_name": "",
      "display_address": "Uttara, Dhaka, Bangladesh"
    }
  ],
  "message": "Success",
  "status": true
}
```

```java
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
```

### Request Body for PairWise Route Summary

```json
{
  "pairs": [
    {
      "id": 1,
      "src": {
        "lat": 23.8113,
        "lon": 90.4135
      },
      "dest": {
        "lat": 23.7815,
        "lon": 90.4123
      },
      "mode": "bicycle"
    },
    {
      "id": 2,
      "src": {
        "lat": 23.8123,
        "lon": 90.4145
      },
      "dest": {
        "lat": 23.7825,
        "lon": 90.4133
      },
      "mode": "bicycle"
    },
    {
      "id": 3,
      "src": {
        "lat": 23.8133,
        "lon": 90.4155
      },
      "dest": {
        "lat": 23.7835,
        "lon": 90.4143
      },
      "mode": "bicycle"
    }
  ]
}
```

### Response for PairWise Route Summary

```json
{
  "data": {
    "routeSummaries": [
      {
        "id": 1,
        "distanceInMeters": 4251.1,
        "etaInSeconds": 1098.4,
        "geometry": "etipCk{yfPBfBdK_@fKgKzD_BjFABrAb_@y@`BfJlU{AJrAf_@cMx[oERjDjTH@lJzH@?dK"
      },
      {
        "id": 2,
        "distanceInMeters": 4279,
        "etaInSeconds": 1125.4,
        "geometry": "{yipCkazfP|CEZlH|GSxCe@tImJzD_BjFABrAlWeAtFJ`BfJlU{AJrAf_@cMx[oERjDtX?JdNgAfA"
      },
      {
        "id": 3,
        "distanceInMeters": 4039.2,
        "etaInSeconds": 1149.7,
        "geometry": "{_jpCohzfPCcCxZoDLdBlFhBrBUlAbCzFGBrAb_@y@`BfJlU{AJrAf_@cMx[oERjDlGJBpChDE@fDlAdA"
      }
    ]
  },
  "message": "Success",
  "status": true
}
```

## MultiSourceSummary

```java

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

```

### Request Body for MultiSourceSummary

```json
{
  "sources": [
    {
      "id": 1,
      "lat": 23.7805733,
      "lon": 90.2792399,
      "mode": "car"
    },
    {
      "id": 2,
      "lat": 23.75,
      "lon": 90.36,
      "mode": "car"
    },
    {
      "id": 3,
      "lat": 23.7,
      "lon": 90.42,
      "mode": "car"
    },
    {
      "id": 4,
      "lat": 23.7654321,
      "lon": 90.3456789,
      "mode": "car"
    },
    {
      "id": 5,
      "lat": 23.7123456,
      "lon": 90.3765432,
      "mode": "car"
    }
  ],
  "destination": {
    "lat": 23.810332,
    "lon": 90.412518
  }
}
```

### Response for MultiSourceSummary

```json
{
  "data": {
    "routeSummaries": [
      {
        "id": 1,
        "distanceInMeters": 23782.9,
        "etaInSeconds": 1720,
        "geometry": "}}cpCky_fPcThEiJvKsh@^rCpi@wDhOcK~NjKoPhDeP}I{gAq@si@r_@wtC~@a_@aBi^`EmN~Q_Y`Ryt@|@}v@urAgKa~@}fBqDoV`Ee\\r`@sk@dNyc@hn@uCvAkV_z@yMkc@mZu]_DiAyXqBuA~Bo@{a@iu@ne@s@BfB"
      },
      {
        "id": 2,
        "distanceInMeters": 13421.4,
        "etaInSeconds": 1084.4,
        "geometry": "wt}oC}lofPoBt@Z~Hyb@~GoDq]``@_e@_\\}m@yIfEg@wAyDa}A}a@nCo_AaEuCuSoMaZsEgDchE_^[oC~BE{a@iu@ne@s@BfB"
      },
      {
        "id": 3,
        "distanceInMeters": 15209.7,
        "etaInSeconds": 1286,
        "geometry": "y{soCgb{fP?oFeM`Iqe@wCi_@ph@YfK}sAuBcAbIaz@Zu@~H}h@u`@eHpIgXo@ckCsnAanAmAazC~ZvIv]}LhEuAtP"
      },
      {
        "id": 4,
        "distanceInMeters": 14226.4,
        "etaInSeconds": 1133.5,
        "geometry": "cu`pCstlfPqBXs@kEzUsMfg@mn@oDq]``@_e@_\\}m@yIfEg@wAqD{|Aeb@hCo_AaEuCuSoMaZsEgDchE_^[oC~BE{a@iu@ne@s@BfB"
      },
      {
        "id": 5,
        "distanceInMeters": 16557,
        "etaInSeconds": 1388.2,
        "geometry": "ghvoCktrfP}JoH}HhJwB`Xqz@_YtD{OeKoSoH}z@dC{TctAwAk~B~h@esAmCyX_t@chE_^w^_z@re@r@"
      }
    ]
  },
  "message": "Success",
  "status": true
}
```

### SearchV2
```java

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

```
### Response for SearchV2

```json
{
  "data": {
    "items": [
      {
        "placeId": "ChIJ3XRwXtDFVTcRxwCfBAOIxdE",
        "lat": 23.8758547,
        "lon": 90.3795438,
        "types": [
          "political",
          "sublocality",
          "sublocality_level_1"
        ],
        "address": "Uttara, Dhaka, Bangladesh",
        "houseNumber": "",
        "houseName": "",
        "street": "",
        "phone": "",
        "website": "",
        "country": "Bangladesh",
        "city": "Dhaka",
        "thana": "Uttara",
        "division": "Dhaka",
        "district": "Dhaka",
        "postalCode": "",
        "plusCode": "",
        "sublocality": "Uttara",
        "localArea": "Uttara, Dhaka"
      },
      {
        "placeId": "ChIJ3XRwXtDFVTcRxwCfBAOIxdE",
        "lat": 23.8758547,
        "lon": 90.3795438,
        "types": [
          "political",
          "sublocality",
          "sublocality_level_1"
        ],
        "address": "Uttara, Dhaka, Bangladesh",
        "houseNumber": "",
        "houseName": "",
        "street": "",
        "phone": "",
        "website": "",
        "country": "Bangladesh",
        "city": "Dhaka",
        "thana": "Uttara",
        "division": "Dhaka",
        "district": "Dhaka",
        "postalCode": "",
        "plusCode": "",
        "sublocality": "Uttara",
        "localArea": "Uttara, Dhaka"
      }
    ],
    "itemsPerPage": 10,
    "pageNumber": 1,
    "totalItems": 2,
    "totalPages": 1
  },
  "message": "Success",
  "status": true
}


```

### ReverseV2
```java
private static void testReverseV2() {
    new Thread(() -> {
        long startTime = System.currentTimeMillis();

        TNMapSDK sdk = TNMapSDK.getInstance(KEY_API_KEY, KEY_PACKAGE_NAME);

        // Build the reverse geocode request
        ReverseV2Request request = new ReverseV2Request.Builder(23.79867525253043, 90.43492635249602)
                .acceptLanguage("en")  // optional
                .radius("5km")         // optional 5km/ 1km
                .page(1)               // optional
                .limit(10)             // optional
                .build();

        // Call reverseGeocodeV2 with callback
        sdk.reverseGeocodeV4(request, new TNMapSDK.ResponseCallback<String>() {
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

```

### Response for ReverseV2

```json
{
  "data": {
    "items": [
      {
        "placeId": "ChIJ4bPMmMjHVTcRfnJtYEdmpJs",
        "lat": 23.798647,
        "lon": 90.4348182,
        "types": [
          "route"
        ],
        "address": "Madani Ave, Dhaka 1212, Bangladesh",
        "houseNumber": "",
        "houseName": "",
        "street": "Madani Avenue",
        "phone": "",
        "website": "",
        "country": "Bangladesh",
        "city": "Dhaka",
        "thana": "Badda",
        "division": "Dhaka",
        "district": "Dhaka",
        "postalCode": "",
        "plusCode": "",
        "sublocality": "Badda",
        "localArea": "Madani Avenue, Badda, Dhaka, 1212"
      },
      {
        "placeId": "EiEyNDAgTWFkYW5pIEF2ZSwgRGhha2EsIEJhbmdsYWRlc2giGxIZChQKEgkDL1FTz8dVNxFlqyrlUJsq-RDwAQ",
        "lat": 23.798665,
        "lon": 90.43496809999999,
        "types": [
          "street_address"
        ],
        "address": "240 Madani Ave, Dhaka, Bangladesh",
        "houseNumber": "",
        "houseName": "",
        "street": "Madani Avenue",
        "phone": "",
        "website": "",
        "country": "Bangladesh",
        "city": "Dhaka",
        "thana": "",
        "division": "Dhaka",
        "district": "Dhaka",
        "postalCode": "",
        "plusCode": "",
        "sublocality": "",
        "localArea": "Madani Avenue, Dhaka"
      }
    ],
    "itemsPerPage": 10,
    "pageNumber": 1,
    "totalItems": 7,
    "totalPages": 1
  },
  "message": "Success",
  "status": true
}

```

### SearchWithBbox

```java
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
```


### Response for SearchWithBbox

```json
{
  "data": {
    "items": [
      {
        "placeId": "ChIJ3XRwXtDFVTcRxwCfBAOIxdE",
        "lat": 23.8758547,
        "lon": 90.3795438,
        "types": [
          "political",
          "sublocality",
          "sublocality_level_1"
        ],
        "address": "Uttara, Dhaka, Bangladesh",
        "houseNumber": "",
        "houseName": "",
        "street": "",
        "phone": "",
        "website": "",
        "country": "Bangladesh",
        "city": "Dhaka",
        "thana": "Uttara",
        "division": "Dhaka",
        "district": "Dhaka",
        "postalCode": "",
        "plusCode": "",
        "sublocality": "Uttara",
        "localArea": "Uttara, Dhaka"
      }
    ],
    "itemsPerPage": 10,
    "pageNumber": 1,
    "totalItems": 1,
    "totalPages": 1
  },
  "message": "Success",
  "status": true
}
```

### SearchByRadius
```java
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
```

### Response for SearchByRadius

```json
{
  "data": {
    "items": [
      {
        "placeId": "ChIJp4vhgO2qrTARa_zhxOAoLQ8",
        "lat": 23.684994,
        "lon": 90.356331,
        "types": [
          "country",
          "political"
        ],
        "address": "Bangladesh",
        "houseNumber": "",
        "houseName": "",
        "street": "",
        "phone": "",
        "website": "",
        "country": "Bangladesh",
        "city": "",
        "thana": "",
        "division": "",
        "district": "",
        "postalCode": "",
        "plusCode": "",
        "sublocality": "",
        "localArea": ""
      },
      {
        "placeId": "ChIJp4vhgO2qrTARa_zhxOAoLQ8",
        "lat": 23.684994,
        "lon": 90.356331,
        "types": [
          "country",
          "political"
        ],
        "address": "Bangladesh",
        "houseNumber": "",
        "houseName": "",
        "street": "",
        "phone": "",
        "website": "",
        "country": "Bangladesh",
        "city": "",
        "thana": "",
        "division": "",
        "district": "",
        "postalCode": "",
        "plusCode": "",
        "sublocality": "",
        "localArea": ""
      }
    ],
    "itemsPerPage": 10,
    "pageNumber": 1,
    "totalItems": 10,
    "totalPages": 1
  },
  "message": "Success",
  "status": true
}
```

### SearchByPlaceID

```java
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
```

### Response for SearchByPlaceID

```json
{
  "data": {
    "placeId": "ChIJ3XRwXtDFVTcRxwCfBAOIxdE",
    "lat": 23.8758547,
    "lon": 90.3795438,
    "types": [
      "political",
      "sublocality",
      "sublocality_level_1"
    ],
    "address": "Uttara, Dhaka, Bangladesh",
    "houseNumber": "",
    "houseName": "",
    "street": "",
    "phone": "",
    "website": "",
    "country": "bangladesh",
    "city": "dhaka",
    "thana": "uttara",
    "division": "dhaka",
    "district": "dhaka",
    "postalCode": "",
    "plusCode": "",
    "sublocality": "Uttara",
    "localArea": "Uttara, Dhaka"
  },
  "message": "Success",
  "status": true
}
```

### MultiStopPoints
```java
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
```

### Response for MultiStopPoints

```json
{
  "data": {
    "distanceInMeters": 12784.900207519531,
    "etaInSeconds": 3396.6000061035156,
    "routeSummaries": [
      {
        "id": 1,
        "source": {
          "lat": 23.809973415982903,
          "lon": 90.35697149649764
        },
        "stopPoint": {
          "lat": 23.81038738311683,
          "lon": 90.36203008256733
        },
        "distanceInMeters": 774.2,
        "etaInSeconds": 242.1,
        "geometry": "qjipCiznfPQ_A~Dy@p@[dBi@wCaJkBiH_AL]wDmAN"
      },
      {
        "id": 2,
        "source": {
          "lat": 23.81038738311683,
          "lon": 90.36203008256733
        },
        "stopPoint": {
          "lat": 23.798308134287165,
          "lon": 90.43522641639149
        },
        "distanceInMeters": 12010.7,
        "etaInSeconds": 3154.5,
        "geometry": "{mipCoyofP^oX{@_InSyD?}IpE{Yvb@mn@`Ke^zAOdBaMoAQOyIpBu@ZoDqEk@TmDeTuFqOaPeHsDu]_DiAyXuAN[eB~Bo@uGmIeY{j@rGEOaMeBaAJmKnJeArGuElAuN~S]rcAiLwB{`@~EyCFkJgAuDlHCe@uD`AuDsAyDmCt@}Ak@{Cl@Cm@"
      }
    ]
  },
  "message": "Success",
  "status": true
}
```

## Support

For any issues or support, contact the **TNMaps team** or refer to the official documentation.

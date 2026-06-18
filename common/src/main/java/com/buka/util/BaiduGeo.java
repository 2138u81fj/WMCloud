package com.buka.util;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BaiduGeo {
    private String province;
    private String city;

    double lng;
    double lat;

    public BaiduGeo(String province, String city) {
        this.province = province;
        this.city = city;
    }

    public BaiduGeo(double lng, double lat) {
        this.lng = lng;
        this.lat = lat;
    }
}

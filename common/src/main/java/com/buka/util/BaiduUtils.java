package com.buka.util;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

//@ConditionalOnProperty(prefix = "baidu", name = "ak")
@ConfigurationProperties(prefix = "baidu")
@Component
@Data
public class BaiduUtils {
    @Autowired
    private RestTemplate restTemplate;

    private static final String reverseGeo = "https://api.map.baidu.com/reverse_geocoding/v3/?ak=%s&extensions_poi=1&entire_poi=1&sort_strategy=distance&output=json&coordtype=bd09ll&location=%s,%s";
    private static final String geocoding = "https://api.map.baidu.com/geocoding/v3/?address=%s&output=json&ak=%s";
    private static final String directionlite = "https://api.map.baidu.com/directionlite/v1/riding?origin=%s,%s&destination=%s,%s&ak=%s";
    private String ak;

    public Integer getDistanceByLngLat(double lng1, double lat1, double lng2, double lat2) {
        String oLng = String.format("%.6f", lng1);
        String oLat = String.format("%.6f", lat1);
        String dLng = String.format("%.6f", lng2);
        String dLat = String.format("%.6f", lat2);
        String url = String.format(directionlite, oLat, oLng, dLat, dLng, ak);
        String forObject = restTemplate.getForObject(url, String.class);
        if (forObject == null) {
            return null;
        }
        JSONObject jsonObject = JSON.parseObject(forObject);
        Integer state = jsonObject.getInteger("status");
        if (state != null && state == 0) {
            JSONObject result = jsonObject.getJSONObject("result");
            JSONArray routes = result.getJSONArray("routes");
            if (routes != null && !routes.isEmpty()) {
                return routes.getJSONObject(0).getInteger("distance");
            } else {
                return null;
            }
        }
        return null;
    }

    public BaiduGeo getLngLatByAddress(String address) {
        String url = String.format(geocoding, address, ak);
        String forObject = restTemplate.getForObject(url, String.class);
        if (forObject == null) {
            return null;
        }
        JSONObject jsonObject = JSON.parseObject(forObject);
        Integer state = jsonObject.getInteger("status");
        if (state != null && state == 0) {
            JSONObject result = jsonObject.getJSONObject("result");
            JSONObject location = result.getJSONObject("location");
            return new BaiduGeo(location.getDouble("lng"), location.getDouble("lat"));
        }
        return null;
    }

    public BaiduGeo getProvinceCityByLngLat(String lng, String lat) {
        String url = String.format(reverseGeo, ak, lat, lng);
        String forObject = restTemplate.getForObject(url, String.class);
        if (forObject == null) {
            return null;
        }
        JSONObject jsonObject = JSON.parseObject(forObject);
        Integer state = jsonObject.getInteger("status");
        if (state != null && state == 0) {
            JSONObject result = jsonObject.getJSONObject("result");
            JSONObject addressComponent = result.getJSONObject("addressComponent");
            String province = addressComponent.getString("province");
            String city = addressComponent.getString("city");
            return new BaiduGeo(province, city);
        }
        return null;
    }
}
